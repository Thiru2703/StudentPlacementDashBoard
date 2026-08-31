import java.util.*;
class ElectionMember{
    int id;
    String Name;
    String Gender;
    int Votes;
    ElectionMember(int id,String name,String gender) {
        this.id = id;
        this.Name = name;
        this.Gender = gender;
    }
}
class Voter{
    int Voter_id;
    String gender;
    Voter(int id,String gender){
        this.Voter_id=id;
        this.gender=gender;
    }
}
class place{
    int Ward_no;

}

class Operations{
    Scanner sc=new Scanner(System.in);
    Stack<ElectionMember> Members=new Stack<>();
    Stack<Voter> Voters=new Stack<>();


    public void AddMembers(){
        System.out.println("Enter the No.of Members:");



    }


}















public class Election_System {
}
