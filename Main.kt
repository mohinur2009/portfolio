
import java.time.LocalDateTime

data class Language(val name: String,val level: String,val years: Int){

}
data class Honor(val name: String,val year: Int){

}
data class TestScore(val name: String,val year: Int,val score: Double){

}
class Project(val name: String,val projectId: String,val description: String){
    val ratings = mutableListOf<Rating>()
    fun getAverageRating():Double {
        var sum=0
        if (ratings.isEmpty()) {
            return 0.0
        }
        for (rating in ratings) {
            sum+=rating.score
        }
        return sum.toDouble()/ratings.size
    } }
data class Post(val id: String,val topic: String,val content: String,val author: String,val post_time: LocalDateTime){

}
data class Comment(val id: String,val postId: String,val content: String,val author: String){

}

data class Rating(val userId: String,val score: Int,val ratedBy: String){

}
class User(val id: String,val name: String,val dateOfBirth: String,val phoneNumber: String,val recStatus: String) {
    val languages = mutableListOf<Language>()
    val honors = mutableListOf<Honor>()
    val testScores = mutableListOf<TestScore>()
    val projects = mutableListOf<Project>()

    val greenColor = "\u001b[32m"
    val reset = "\u001b[0m"
    fun displayProfile(){
        println("\n---- PORTFOLIO ----")
        println("Ism:$name")
        println("Tug'ilgan sana:$dateOfBirth")
        println("Telefon:$phoneNumber")
        if (languages.size>0) {

            println(greenColor+"\nTillar:"+reset)
            for (lang in languages) {
                println("${lang.name}-${lang.level}-${lang.years} yil")
            }
        }
        if (honors.size>0) {
            println(greenColor+"\nYutuqlar:"+reset)
            for (honor in honors) {
                println("${honor.name} [${honor.year}]")
            }
        }

        if (testScores.size>0) {
            println(greenColor+"\nTestlar:"+reset)
            for (test in testScores) {
                println("${test.name}-${test.score} ball (${test.year})")
            }
        }
        if (projects.size>0) {
            println(greenColor+"\nProyektlar:"+reset)
            for (project in projects) {
                println("${project.name}: ${project.description}:${project.projectId}")
            } }
    }
}
class LinkedIn {
    val users=mutableMapOf<String, User>()
    val allPosts= mutableListOf<Post>()
    val allProjects=mutableMapOf<String,Project>()
    var currentUser:User? = null
    var userCounter=1
    var postCounter=1
    var commentCounter=1
    var projectCountger=1
    fun start() {
        var running=true
        while (running) {
            println("\n---- ASOSIY MENYU ----")
            println("1.Ro'yxatdan o'tish")
            println("2.Kirish")
            println("3.Chiqish")
            print("Tanlov: ")
            val choice = readln().toInt()

            when (choice) {
                1-> addUser()
                2-> login()
                3-> running=false
            }
        }
    }
    fun userMenu() {
        val user=currentUser
        if (user==null) {
            return
        }
        var inMenu= true
        while (inMenu) {
            println("\n---- MENYU ----")
            println("1.Profil")
            println("2.Til qo'shish")
            println("3.Yutuq qo'shish")
            println("4.Test qo'shish")
            println("5.Proyekt qo'shish")
            println("6.Post qo'shish")
            println("7.Postlar")
            println("8.Izoh qo'shish")
            println("9.Izoh o'chirish")
            println("10.Baho berish(Project)")
            println("11.Reytinglar(Project uchun)")
            println("12.Bitta post uchun yozilgan fikrlar")
            println("13.Chiqish")
            print("Tanlov: ")
            val choice = readln().toInt()
            when (choice) {
                1-> user.displayProfile()
                2-> addLanguages(user)
                3-> addHonor(user)
                4-> addTestScore(user)
                5-> addProject(user)
                6-> addPost(user)
                7-> viewPosts()
                8-> addComment(user)
                9-> removeComment(user)
                10-> rateUser(user)
                11-> showRatings()
                12->allComments(user)
                13-> inMenu= false
            }
        }
    }
    fun addUser() {
        println("\n---- RO'YXATDAN O'TISH ----")
        print("Ism va Familiya: ")
        val name=readln()
        print("Tug'ilgan sana (DD/MM/YYYY): ")
        val dob=readln()
        print("Telefon (+998): ")
        val phone=readln()
        print("Tavsiya ko'rishni xohlaysizmi? (Ha/Yo'q): ")
        val rec=readln()
        val id="USER$userCounter"
        userCounter+=1
        val user=User(id, name, dob, phone, rec)
        users[id]=user
        currentUser=user
        println("Ro'yxatdan o'tdingiz! ID: $id")
        userMenu()
    }
    fun login() {
        print("\nUser ID: ")
        val id=readln()
        val user=users[id]
        if (user!=null) {
            currentUser=user
            println("Xush kelibsiz!")
            userMenu()
        } else {
            println("User topilmadi!")
        }
    }
    fun addLanguages(user: User) {
        var adding = true
        while (adding) {
            println("\n---- TIL QO'SHISH ----")
            print("Til: ")
            val name=readln()
            println("1.Boshlang'ich")
            println("2.O'rtacha")
            println("3.Oliy")
            println("4.Ona tilim")
            print("Daraja: ")
            val levelChoice=readln().toInt()
            var level ="Boshlang'ich"
            when (levelChoice) {
                1-> level="Boshlang'ich"
                2-> level="O'rtacha"
                3-> level="Oliy"
                4-> level="Ona tilim"
            }
            print("Necha yil: ")
            val years=readln().toInt()
            val language=Language(name, level, years)
            user.languages.add(language)
            println("Qo'shildi!")

            print("Yana qo'shasizmi? (Ha/Yo'q): ")
            val answer=readln()
            if (answer!="Ha") {
                adding=false
            }
        }
    }



    fun addHonor(user: User) {
        var adding=true
        while (adding) {
            println("\n---- YUTUQ QO'SHISH ----")
            print("Yutuq nomi: ")
            val name=readln()
            print("Yili: ")
            val year=readln().toInt()
            val honor=Honor(name, year)
            user.honors.add(honor)
            println("Qo'shildi!")

            print("Yana qo'shasizmi? (Ha/Yo'q): ")
            val answer=readln()
            if (answer!="Ha") {
                adding=false
            }
        }
    }

    fun addTestScore(user: User) {
        var adding=true
        while (adding) {
            println("\n----TEST QO'SHISH----")
            print("Test nomi: ")
            val name=readln()
            print("Yili: ")
            val year=readln().toInt()
            print("Ball: ")
            val score=readln().toDouble()
            val test=TestScore(name, year, score)
            user.testScores.add(test)
            println("Qo'shildi!")

            print("Yana qo'shasizmi? (Ha/Yo'q): ")
            val answer=readln()
            if (answer!="Ha") {
                adding= false
            }
        }
    }

    fun addProject(user: User) {
        var adding=true
        while (adding) {
            println("\n---- PROYEKT QO'SHISH -----")
            print("Proyekt nomi: ")
            val name = readln()
            print("Ta'rif: ")
            val desc = readln()
            val id="PROJECT$projectCountger"
            projectCountger+=1
            val project=Project(name, id,desc)
            user.projects.add(project)
            println("Qo'shildi!")
            allProjects[id]=project

            println("Project qo'shildi! ID: $id")
            print("Yana qo'shasizmi? (Ha/Yo'q): ")
            val answer=readln()
            if (answer!="Ha") {
                adding=false
            }
        }

    }
    fun addPost(user: User) {
        println("\n---- POST QO'SHISH ----")
        print("Mavzu: ")
        val topic=readln()
        print("Matn: ")
        val content=readln()

        val id="POST$postCounter"
        postCounter =postCounter+1
        var dateofpost= LocalDateTime.now()
        val post=Post(id, topic, content, user.name,dateofpost)
        allPosts.add(post)
        println("Post qo'shildi! ID: $id")
    }
    fun viewPosts() {
        println("\n---- POSTLAR----")
        if (allPosts.size==0) {
            println("Postlar yo'q")
            return
        }
        for (post in allPosts) {
            println("\n[${post.id}] ${post.topic}")
            println("Muallif: ${post.author}")
            println("Joylangan vaqt: ${post.post_time}")
            println("${post.content}")

            println("---")
        }
    }
    var comments=mutableListOf<Comment>()
    fun addComment(user: User) {
        println("\n---- IZOH QO'SHISH ----")
        print("Post ID: ")
        val postId=readln()
        print("Izoh: ")
        val content=readln()
        val id="COMMENT$commentCounter"
        commentCounter+= 1
        val comment=Comment(id, postId, content, user.name)
        println("Izoh qo'shildi! ID: $id")
        comments.add(comment)

    }
    fun allComments(user:User){
        println("\n----POST COMMENTLARI----")
        println("Post ID: ")
        val post_id=readln()
        for(post in comments){
            if(post.postId==post_id){
                println(post)
            }
        }

    }
    fun removeComment(user: User) {
        println("\n----IZOH O'CHIRISH----")
        print("Comment ID: ")
        val commentId=readln()
        val removed=comments.removeAll { it.id == commentId }
        if (removed) {
            println("O'chirildi!")
        } else {
            println("Izoh topilmadi!")
        }
    }
    fun rateUser(rater: User) {
        println("\n---- BAHO BERISH ----")
        print("Project ID: ")
        val userId=readln()
        val user=allProjects[userId]
        if (user!= null) {
            print("Ball (1-5): ")
            val score=readln().toInt()

            val rating=Rating(user.projectId, score, rater.name)
            user.ratings.add(rating)

            println("Baho qo'shildi!")
        } else {
            println("Project topilmadi!")
        }
    }
    val red = "\u001b[31m"
    val reset = "\u001b[0m"
    fun showRatings() {
        println("\n----REYTINGLAR -----")
        for (user in allProjects.values) {
            println("${user.name}-Reyting:"+red+user.getAverageRating()+reset)
        }
    }
}

fun main() {
    val linkedin1=LinkedIn()
    linkedin1.start()
}
