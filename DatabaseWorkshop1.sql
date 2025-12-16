CREATE TABLE tblUsers (
    userID VARCHAR(50) PRIMARY KEY NOT NULL,
    fullName NVARCHAR(500) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phoneNumber VARCHAR(15) NOT NULL,
    roleID NVARCHAR(5) NOT NULL,  -- 'ADM' (Admin), 'USR' (User), 'STF' (Staff)
    password VARCHAR(50) NOT NULL
);
CREATE TABLE tblServices (
    serviceID VARCHAR(50) PRIMARY KEY NOT NULL,
    serviceName NVARCHAR(200) NOT NULL,
    description NVARCHAR(1000) NOT NULL,
    price DECIMAL(18, 2) NOT NULL
);
CREATE TABLE tblAppointments (
    appointmentID VARCHAR(50) PRIMARY KEY NOT NULL,
    userID VARCHAR(50) NOT NULL,
    serviceID VARCHAR(50) NOT NULL,
    appointmentDate DATETIME NOT NULL,
    status NVARCHAR(20) NOT NULL,  -- 'Pending', 'Completed', 'Cancelled'
    staffID VARCHAR(50) NULL,  -- The staff member assigned to the appointment
    FOREIGN KEY (userID) REFERENCES tblUsers(userID),
    FOREIGN KEY (serviceID) REFERENCES tblServices(serviceID),
    FOREIGN KEY (staffID) REFERENCES tblUsers(userID)
);
CREATE TABLE tblReviews (
    reviewID VARCHAR(50) PRIMARY KEY NOT NULL,
    userID VARCHAR(50) NOT NULL,
    serviceID VARCHAR(50) NOT NULL,
    rating INT CHECK (rating BETWEEN 1 AND 5) NOT NULL,
    comments NVARCHAR(1000),
    FOREIGN KEY (userID) REFERENCES tblUsers(userID),
    FOREIGN KEY (serviceID) REFERENCES tblServices(serviceID)
);
INSERT INTO tblUsers (userID, fullName, email, phoneNumber, roleID, password) VALUES
('admin1', 'Admin User', 'admin@example.com', '1234567890', 'ADM', 'adminpass'),
('user1', 'John Doe', 'john@example.com', '0987654321', 'USR', 'userpass'),
('staff1', 'Staff Member', 'staff@example.com', '1122334455', 'STF', 'staffpass');
INSERT INTO tblServices (serviceID, serviceName, description, price) VALUES
('svc1', 'Full-Body Massage', 'A relaxing full-body massage.', 50.00),
('svc2', 'Facial Treatment', 'Rejuvenating facial treatment.', 40.00);
go
ALTER TABLE tblAppointments ADD note NVARCHAR(1000) NULL;
ALTER TABLE tblUsers ADD isVIP BIT DEFAULT 0;
UPDATE tblUsers 
SET isVIP = 0 
WHERE roleID = 'USR' AND isVIP IS NULL;
ALTER TABLE tblReviews ADD status BIT NOT NULL DEFAULT 1;
ALTER TABLE tblServices ADD status BIT NOT NULL DEFAULT 0;
