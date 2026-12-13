public class Proxy{
    // proxy actions in a room
    // maybe make a currentProxy variable
    // use current variable to determine which proxy gets made, if any are made
    // room description will be set to "proxy"
    String name;
    int proxyNumber;
    String[] proxyDesc;

    // make amessage that says "you enter the static with [proxy.name] as your guide."

    public Proxy(String input, int num){
        name = input;
        proxyNumber = num;
        // set things based on the name

        // proxyDesc String array to hold everything?
        // roomDesc()

        // setRoomDesc()?
        // if name.equals([whatever]){
        // set specific static rooms to have the corresponding descriptions
        // the empty rooms will pick from one of their general descriptions
        // }

        // when in a proxy's static room, they will ask the player if they wish to leave

        // Angel of Static's room has 3 possible dialogue options
        // so her setRoomDesc will be determined by rng
    }
}
