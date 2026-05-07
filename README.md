# MASARY | Intelligent Vehicle Parking System
# Overview 
MASARY is an automated IoT-driven ecosystem developed to solve urban parking challenges by limiting violations and optimizing slot management. The system bridges physical hardware with cloud intelligence to provide real-time monitoring and automated access control.
# 🛠 My Technical Focus: 
Communication & Cloud Backbone While this was a collaborative effort, my primary engineering contributions focused on the system's "nerves" and cloud integration:
- NodeMCU Implementation: Engineered the firmware for the NodeMCU ESP8266 to facilitate seamless data transfer between the local sensor network and the cloud environment.  
- System Synchronization: Developed the logic for real-time state updates, ensuring that physical parking data (slot availability and vehicle identification) is accurately reflected in the digital interface.  
- IoT Connectivity: Optimized the communication protocols to ensure low-latency data streaming from the hardware layer to the end-user application. 
# 🚀 System Features & Tech Stack * Intelligence: 
Integrated AI and Image Processing for automated license plate recognition and vehicle identification.  
Hardware Layer:
- Controllers: Arduino Mega (Master Controller) and NodeMCU (Communication Module).  
- Sensors: RC522 RFID for secure authentication, IR Sensors for vehicle detection, and ESP32-CAM for visual processing. 
- Actuators: Precision Servo Motors for automated gate control.  
- Ecosystem: Built on an IoT framework that enables remote slot booking, navigation, and automated violation detection.  
