import java.io.File;
import java.io.IOException;
public class Filehandling {

	public static void main(String[] args) throws IOException {
		//the java provide the file class so we create the file object using that class
		File f=new File("D:\\Textfiles\\resume.txt");//it is absolute path type
		//File f=new File("./resue.txt");//this is the relative path just dot and write your pathname
		//file creation operator
		System.out.println(f.createNewFile());
		//file deletion operator
		System.out.println(f.delete());
		//exists the file is consist or not
		System.out.println(f.exists());
		//isHidden it tell the the files is hidden or not
		System.out.println(f.isHidden());
		/*canWrite operation this operation is tell the file is access or reading or writing purpose
		 * they show true it only writing purpose
		 * they show false they only reading purpose
		 * is the file is reading purpose we change into a writing using setWritable operator
		 */
		System.out.println(f.canWrite());//this line check the reading or writing
		f.setWritable(true);//this line show is the it is read only it can change into a writing 
		System.out.println(f.canWrite());//here writing purpose come
		if(f.exists()) {
			f.delete();
		}
		System.out.println(f.createNewFile());
	}

}
