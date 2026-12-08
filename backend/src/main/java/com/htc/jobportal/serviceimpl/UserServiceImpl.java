package com.htc.jobportal.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.htc.jobportal.entity.Employer;
import com.htc.jobportal.entity.JobSeeker;
import com.htc.jobportal.entity.User;
import com.htc.jobportal.exception.UserNotFoundException;
import com.htc.jobportal.repository.EmployerRepository;
import com.htc.jobportal.repository.JobSeekerRepository;
import com.htc.jobportal.repository.UserRepository;
import com.htc.jobportal.service.UserService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {
	@Autowired
    private UserRepository userRepository;
	@Autowired
    private EmployerRepository employerRepository;
	@Autowired
    private JobSeekerRepository jobSeekerRepository;
	
	@Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Override
    public User createUser(User user) {
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id){
//    	public User getUserById(Long id) throws UserNotFoundException{
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @Override
    public User updateUser(Long id, User userDetails) {
        User existingUser = getUserById(id);
        
        //common fields
        existingUser.setFirst_name(userDetails.getFirst_name());
        existingUser.setLast_name(userDetails.getLast_name());
        existingUser.setEmail(userDetails.getEmail());
        existingUser.setPassword(userDetails.getPassword());
        existingUser.setAddress(userDetails.getAddress());
        existingUser.setRole(userDetails.getRole());
        
        // Type-specific updates
        if (existingUser instanceof JobSeeker && userDetails instanceof JobSeeker) {
            JobSeeker existingJS = (JobSeeker) existingUser;
            JobSeeker updatedJS = (JobSeeker) userDetails;
           
            existingJS.setResume_url(updatedJS.getResume_url());
            existingJS.setSkills(updatedJS.getSkills());
            existingJS.setExp_years(updatedJS.getExp_years());

        } else if (existingUser instanceof Employer && userDetails instanceof Employer) {
            Employer existingEmp = (Employer) existingUser;
            Employer updatedEmp = (Employer) userDetails;
            
            existingEmp.setCompany_name(updatedEmp.getCompany_name());
            existingEmp.setIndustry(updatedEmp.getIndustry());
            existingEmp.setLocation(updatedEmp.getLocation());
        }

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }
}
