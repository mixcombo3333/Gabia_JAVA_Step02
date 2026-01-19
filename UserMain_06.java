import java.util.Scanner;

public class UserMain_06 {

    private Scanner scanner = new Scanner(System.in);
    private UserDAO userDAO = new UserDAO();

    public static void main(String[] args) {
        UserMain_06 userMain = new UserMain_06();
        userMain.start();
    }

    public void start(){
        while(true){
            System.out.println();
			System.out.println("[메인메뉴] User");
			System.out.println("------------------------------------------------------");
			System.out.println("1. Create | 2. Read | 3. Remove | 4. Update | 5. Exit");
			System.out.println("------------------------------------------------------");
			System.out.print("메뉴 선택 >> ");
			int menu = Integer.parseInt(scanner.nextLine());

            switch (menu) {
                case 1 -> userCreate();
                case 2 -> userRead();
                case 3 -> userRemove();
                case 4 -> userUpdate();
                case 5 -> System.out.println(0);
                    
        }// switch end
    }  //
        
    }// start end

    public void userRead(){
        System.out.println("[Read User]");
        System.out.print("아이디: ");
        String userid = scanner.nextLine();
        
        UserDAO user = new UserDAO();

        if(userDAO.select(userid) != null){
            System.out.println();
			System.out.println("조회 결과");
			System.out.println("==============");
			System.out.println("▶ 아이디 : " + user.getUserid());
			System.out.println("▶ 비밀번호 : " + user.getPassword());
			System.out.println("▶ 이메일 : " + user.getEmail());
			System.out.println("▶ 이름 : " + user.getName());
			System.out.println("▶ 나이 : " + user.getName());

        }else{
            System.out.println("사용자 아이디가 존재하지 않습니다.");
        }

    }

    public void userCreate(){
        System.out.println();
        System.out.println("====[Create User]====");
        
        UserDTO inUserDTO = new UserDTO();
        System.out.println("아이디: ");
        String userid = scanner.nextLine();
        inUserDTO.setUserid(userid);
        System.out.print("▶ 비밀번호 : ");
		inUserDTO.setPassword(scanner.nextLine());
		System.out.print("▶ 이메일 : ");
		inUserDTO.setEmail(scanner.nextLine());
		System.out.print("▶ 이름 : ");
		inUserDTO.setName(scanner.nextLine());
		System.out.print("▶ 나이 : ");
		inUserDTO.setAge(Integer.parseInt(scanner.nextLine()));
		System.out.println();
    }// userCreate end

    public void userUpdate(){
        
		System.out.println();
		System.out.println("[user 수정]");
		System.out.println("==============");

		// user 정보를 수정하기 위한 정보 입력받기
		UserDTO updateDto = new UserDTO();
		System.out.print("▶ 아이디 : ");
		updateDto.setUserid(scanner.nextLine());
		System.out.print("▶ 변경 이메일 : ");
		updateDto.setEmail(scanner.nextLine());
		System.out.println();

		int row = userDAO.update(updateDto);
		System.out.println("================================");

		if (row > 0) {
			System.out.printf("%s 로 이메일이 변경되었습니다.\n", updateDto.getEmail());
		} else {
			System.out.printf("%s 로 이메일이 변경되었습니다.\n", updateDto.getEmail());
		}
	}//

	public void userRemove() {
		System.out.println();
		System.out.println("[user 삭제]");
		System.out.println("==============");

		// user 정보를 삭제하기 위한 정보 입력받기
		System.out.print("▶ 아이디 : ");
		String userid = scanner.nextLine();
		System.out.print("▶ 비밀번호 : ");
		String password = scanner.nextLine();
		System.out.println();

		int row = userDAO.delete(userid, password);
		System.out.println("================================");

		if (row > 0) {
			System.out.printf("%s 삭제 완료\n", userid);
		} else {
			System.out.printf("%s 삭제 완료\n", userid);
		}
	}//
    
}
