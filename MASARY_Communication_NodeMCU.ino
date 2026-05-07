#define BLYNK_TEMPLATE_ID "YOUR_TEMPLATE_ID"
#define BLYNK_DEVICE_NAME "MASARY_GATEWAY"
#define BLYNK_AUTH_TOKEN "YOUR_AUTH_TOKEN"

#include <ESP8266WiFi.h>
#include <BlynkSimpleEsp8266.h>

char auth[] = BLYNK_AUTH_TOKEN;
char ssid[] = "YOUR_WIFI_SSID";
char pass[] = "YOUR_WIFI_PASSWORD";

int parkingSlotStatus = 0;

BlynkTimer timer;

void sendSensorData() {
    Blynk.virtualWrite(V1, parkingSlotStatus); 
    Blynk.virtualWrite(V2, WiFi.RSSI());
}

BLYNK_WRITE(V3) {
    int pinValue = param.asInt();
    if (pinValue == 1) {
        Serial.println("GATE_OPEN");
    } else {
        Serial.println("GATE_CLOSE");
    }
}

void setup() {
    Serial.begin(115200);
    Blynk.begin(auth, ssid, pass);
    timer.setInterval(1000L, sendSensorData);
}

void loop() {
    Blynk.run();
    timer.run();
    
    if (Serial.available() > 0) {
        String dataFromMega = Serial.readStringUntil('\n');
        parkingSlotStatus = dataFromMega.toInt();
    }
}