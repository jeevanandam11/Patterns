package patterns;

public class Demo {
	public void pyramid() {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=(2*i-1);j++) {
				System.out.print("*");
			}System.out.println();
		}
		
	}
	public void straightSteps() {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}System.out.println();
		}
		
	}

	public static void main(String[] args) {
		Demo d1=new Demo();
		
		String option=" straightSteps";
		switch (option) {
		case "straightSteps": {
			d1.straightSteps();
			break;
		}
		case "pyramid": {
			d1.pyramid();
			break;
		}
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + option);
		}
		
	}

}
