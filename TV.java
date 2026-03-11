class TV{
    int channel;
    int volumeLevel;
    boolean on;

    TV(){

    }

    void turnOn(){
        on = true;
    }

    void turnOf(){
        on = false;
    }

    void setChannel(int newChannel){
        channel = newChannel;
    }

    void setVolume(int newVolume){
        volumeLevel = newVolume;
    }

    void channelUp(){
        channel++;
    }

    void channelDown(){
        channel--;
    }

    void volumeUp(){
        volumeLevel++;
    }

    void volumedown(){
        volumeLevel--;
    }
}