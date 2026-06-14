package abstraction;
/*
create an interface Playable .
create three abstract methods
1.play 
2.pause
3.stop
create a class musicplayer implementing the Playableinterface
create another method changetrack as a concrete method in this class 
the class musicplayer is implementing all of the methods of playable interface
create another class videoplayer which also implements the playable interface
create the method fastforward as a concrete method in this class
create a main class in whichthe objects of the respective classes are created and executes the methods.
 */

interface Playable {
	void play();

	void pause();

	void stop();

//default method 
//	default void lyrics(){
//	}
	default void stop1() {
		System.out.println("in vehicle");
	}
}

class MusicPlayer implements Playable {
	@Override
	public void play() {
		System.out.println("Play song");
	}

	@Override
	public void pause() {
		System.out.println("pause song");
	}

	@Override
	public void stop() {
		System.out.println("Stop song");
	}

	void changeTrack() {
		System.out.println("Change song");
	}

	public void stop1() {
		System.out.println("in ");
	}
}

class VideoPlayer implements Playable {
	@Override
	public void play() {
		System.out.println("Play song");
	}

	@Override
	public void pause() {
		System.out.println("pause song");
	}

	@Override
	public void stop() {
		System.out.println("Stop song");
	}

	void fastForward() {
		System.out.println("Speed Increased");
	}
}

public class PlayableMain {
	public static void main(String[] args) {
		MusicPlayer music = new MusicPlayer();
		music.changeTrack();
		music.play();
		music.pause();
		music.stop();

		VideoPlayer vid = new VideoPlayer();
		vid.fastForward();
		vid.play();
		vid.pause();
		vid.stop();
	}
}