class Spotify {
    public static void main(String[] music) {

        String musicNames[] = {
            "VarahaRoopam",
            "Mungaru Maleye",
            "Vekamaleya",
            "Smells Like Teen Spirit",
            "Imagine - John Lennon",
            "Hey Jude - The Beatles"
        };

        String varahaRoopam = musicNames[0];
        String mungaruMaleye = musicNames[1];

        int size = musicNames.length;

       /* System.out.println("The number of music names: " + size);
        System.out.println("The names of musics:");
        System.out.println(varahaRoopam);
        System.out.println(mungaruMaleye);*/
for(String musics:musicNames) {
System.out.println(musics);
}
    }
}
