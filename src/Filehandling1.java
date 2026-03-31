import java.io.File;
public class Filehandling1 {

	public static void main(String[] args) {
		File f=new File("./English/");
		System.out.println(f.mkdir());//single folder it will be create 
		System.out.println(f.delete());
		System.out.println(f.mkdirs());
		if(f.exists()) {
			f.delete();
		}
		
	}

}
