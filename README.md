# MASARY | Intelligent Vehicle Parking System
# Overview 
MASARY is an automated IoT-driven ecosystem developed to solve urban parking challenges by limiting violations and optimizing slot management. The system bridges physical hardware with cloud intelligence to provide real-time monitoring and automated access control.

# Engineering Focus: Connectivity & Cloud Integration
In this project, I architected the Communication Backbone, ensuring the seamless flow of data between the physical hardware layer and the digital management interface.  

1. Communication Architecture (NodeMCU ESP8266)
 • Dual-Controller Coordination: Engineered the interface between the Arduino Mega (Logic Layer) and NodeMCU (Communication Layer) to distribute processing loads efficiently.

 • Firmware Development: Optimized the NodeMCU firmware to handle asynchronous data transmission, ensuring that sensor triggers are reflected in the database with sub-second latency.

 • WiFi Stack Management: Implemented robust reconnection logic to ensure system uptime and data integrity during network fluctuations.

2. IoT & Cloud Synchronization
• Real-Time Data Streaming: Developed the logic for streaming live occupancy states from Ultrasonic and IR sensor arrays to the Blynk IoT framework.

• Bidirectional Control: Enabled cloud-to-hardware commands, allowing administrators to manually override gate controls (Servo Motors) via the mobile interface.

• Database Management: Structured the data flow for License Plate Recognition (LPR) results, ensuring that vehicle IDs captured by the ESP32-CAM are correctly logged and timestamped.

# System Architecture Breakdown
Perception & Identification Layer
• AI Vision: Utilized ESP32-CAM for real-time image capture, processed through AI algorithms for License Plate Recognition (LPR).

• Occupancy Detection: A network of IR and Ultrasonic sensors monitors slot availability and detects parking violations (e.g., unauthorized or incorrect vehicle placement).

• User Authentication: Integrated RC522 RFID modules for secure, contact-free user identification at entry/exit points.

Control & Actuation Layer
• Master Control: Arduino Mega 2560 manages the primary logic, sensor polling, and peripheral coordination.

• Access Automation: Servo Motors act as physical barriers, triggered automatically by valid RFID tags or AI-verified plate recognition.

• User Feedback: Integrated I2C LCD displays and Buzzer modules to provide real-time status updates and violation alerts to drivers.

Monitoring & Interface Layer
• IoT Dashboard: A mobile-integrated dashboard providing real-time maps of available slots, navigation support, and remote administrative controls.

• Violation Management: Automated logging system for vehicles exceeding time limits or parking in restricted zones.

# Technical Stack
•  Microcontrollers: NodeMCU (ESP8266), Arduino Mega 2560, ESP32-CAM.

•  Sensors/Modules: RC522 RFID, Ultrasonic (HC-SR04), IR Obstacle Sensors, I2C LCD.

•  Protocols: WiFi, Serial (UART), I2C, SPI.

•  Software: Embedded C++, Arduino IDE, Blynk IoT Framework.
