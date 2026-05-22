public class ArrayAssignment7 {
	public static void main(String[] args) {
		String str = "boy";
		char[] let = {str.charAt(0), str.charAt(1), str.charAt(2)};
		String res = "";
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(j != i) {
					for(int k=0;k<3;k++) {
						if(k != j && k != i) {
							res += "" + let[i]+let[j]+let[k] + " ";
						}
					}
				}
			}
		}
		System.out.println(res);
		String[] result = res.split(" ");
		for(String word: result) System.out.print(word + " ");
		System.out.println();
		String org = result[0];
		for(int i=1;i<result.length;i++) {
			int j=0;
			for(;j<i;j++) {
				if(result[j].equals(result[i])) break;
			}
			if(i == j) org += (" " + result[i]);
		}
		
		System.out.println(org);
		String[] Result = org.split(" ");
	}
}
