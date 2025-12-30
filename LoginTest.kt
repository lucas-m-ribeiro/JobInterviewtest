class HomepageLogin {


    // here can be locators of field and action methods to interact with homepageLogin


}

class secureArea {

    // here can be locators of field and action methods to interact with homepageLogin


}


class SucessfullLoginTest {

    @Test
    fun ShouldLoginSucessfull(){

        OnView(WithId(R.id.username_field))
            .perform(Typetext("tomsmith"))

        OnView(WithId(R.id.password_fiedl))
            .perform(TypeText("SuperSecretPassword"))

        OnView(WithId(R.id.login_button))
            .perform(click())
        
        // here is necessary idleresource to wait background process complete

        OnView(WithId(R.id.secure_area))
            .check(IsDiplayed())

        OnView(WithId(R.id.confirmation_logged_into))
            .check("You logged into a secure area!")
    }

    @Test
    fun ShouldLoginWithUsernameError(){

        OnView(WithId(R.id.username_field))
            .perform(Typetext("lucao"))

        OnView(WithId(R.id.password_fiedl))
            .perform(TypeText("SuperSecretPassword!"))

        OnView(WithId(R.id.login_button))
            .perform(click())
        
        // here is necessary idleresource to wait background process complete

        OnView(WithId(R.id.secure_area))
            .check(isNotDisplay())

        OnView(WithId(R.id.confirmation_logged_into))
            .check("Your username is invalid!")
    }

    @Test
    fun ShouldLoginWithPasswordError(){

        OnView(WithId(R.id.username_field))
            .perform(Typetext("tomsmith"))

        OnView(WithId(R.id.password_fiedl))
            .perform(TypeText("password@123"))

        OnView(WithId(R.id.login_button))
            .perform(click())
        
        // here is necessary idleresource to wait background process complete

        OnView(WithId(R.id.secure_area))
            .check(isNotDisplay())

        OnView(WithId(R.id.confirmation_logged_into))
            .check("Your password is invalid!")
    }
}