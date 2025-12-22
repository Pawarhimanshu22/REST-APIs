package com.tenacious.RestAPIDemo01.service.implementation;

import com.tenacious.RestAPIDemo01.dto.Users;
import com.tenacious.RestAPIDemo01.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImplementation implements UserService  {

    // Male users (previous ones)

    Users himanshu = new Users("Himanshu", "himanshu@gmail.com", "Indore", 21, "Male", "B.Tech", "Software Engineer", "Coding, Reading, Travelling");

    Users rahul = new Users("Rahul", "rahul@gmail.com", "Bhopal", 20, "Male", "B.Tech", "Software Engineer", "Coding, Gaming");

    Users arjun = new Users("Arjun", "arjun@gmail.com", "Mumbai", 24, "Male", "MBA", "Business Analyst", "Cricket, Photography, Music");

    Users vikash = new Users("Vikash", "vikash@gmail.com", "Delhi", 26, "Male", "MCA", "Full Stack Developer", "Movies, Fitness, Cooking");

    Users rohit = new Users("Rohit", "rohit@gmail.com", "Pune", 23, "Male", "B.Tech", "DevOps Engineer", "Football, Travelling, Tech Blogs");

    Users amit = new Users("Amit", "amit@gmail.com", "Bangalore", 27, "Male", "M.Tech", "Data Scientist", "Machine Learning, Books, Yoga");

    Users sanjay = new Users("Sanjay", "sanjay@gmail.com", "Chennai", 25, "Male", "B.E", "Frontend Developer", "Drawing, Swimming, Podcasts");

    Users deepak = new Users("Deepak", "deepak@gmail.com", "Hyderabad", 22, "Male", "BCA", "Mobile App Developer", "Gaming, Badminton, Blogging");

    Users manish = new Users("Manish", "manish@gmail.com", "Kolkata", 28, "Male", "B.Com", "Digital Marketing Manager", "Social Media, Cricket, Food");

    Users karan = new Users("Karan", "karan@gmail.com", "Ahmedabad", 24, "Male", "B.Tech", "System Administrator", "Networking, Chess, Travelling");

    // Female users
    Users priya = new Users("Priya", "priya@gmail.com", "Mumbai", 23, "Female", "B.Tech", "Software Developer", "Dancing, Reading, Shopping");

    Users anita = new Users("Anita", "anita@gmail.com", "Delhi", 25, "Female", "MBA", "Product Manager", "Yoga, Movies, Travelling");

    Users sneha = new Users("Sneha", "sneha@gmail.com", "Bangalore", 22, "Female", "MCA", "UI/UX Designer", "Art, Music, Photography");

    Users kavya = new Users("Kavya", "kavya@gmail.com", "Chennai", 26, "Female", "M.Tech", "Data Analyst", "Books, Cooking, Badminton");

    Users ritu = new Users("Ritu", "ritu@gmail.com", "Pune", 24, "Female", "B.E", "Quality Assurance Engineer", "Singing, Fitness, Blogging");

    Users nisha = new Users("Nisha", "nisha@gmail.com", "Hyderabad", 27, "Female", "B.Tech", "Backend Developer", "Gaming, Swimming, Tech Meetups");

    Users meera = new Users("Meera", "meera@gmail.com", "Kolkata", 21, "Female", "BCA", "Frontend Developer", "Painting, Classical Music, Volunteer Work");

    Users pooja = new Users("Pooja", "pooja@gmail.com", "Jaipur", 28, "Female", "MBA", "Business Development Manager", "Fashion, Cricket, Social Media");

    Users shruti = new Users("Shruti", "shruti@gmail.com", "Indore", 23, "Female", "B.Tech", "DevOps Engineer", "Photography, Trekking, Podcasts");

    Users divya = new Users("Divya", "divya@gmail.com", "Ahmedabad", 25, "Female", "M.Sc", "Research Analyst", "Research, Writing, Chess");

    public List<Users> userList = new ArrayList<>();

    @Value("${user.gender}")
    String usersGender;

    @Override
    public List<Users> getAllUsersData() {
        // Add users to the list
        userList.add(himanshu);
        userList.add(rahul);
        userList.add(arjun);
        userList.add(vikash);
        userList.add(rohit);
        userList.add(amit);
        userList.add(sanjay);
        userList.add(deepak);
        userList.add(manish);
        userList.add(karan);

        userList.add(priya);
        userList.add(anita);
        userList.add(sneha);
        userList.add(kavya);
        userList.add(ritu);
        userList.add(nisha);
        userList.add(meera);
        userList.add(pooja);
        userList.add(shruti);
        userList.add(divya);

        return userList;
    }

    @Override
    public List<Users> filterUsersByGender(List<Users> usersList)
    {
        List<Users> femaleUsers = new ArrayList<>();

        for (Users obj : usersList)
        {
            if (!usersGender.equalsIgnoreCase(obj.getGender()))
            {
                femaleUsers.add(obj);
            }
        }
        return femaleUsers;
    }
}