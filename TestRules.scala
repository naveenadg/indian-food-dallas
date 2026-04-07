class TestRules {
    def testHardcodedSecret() = {
        val password = "super_secret_password_123"
    }

    def testSqlInjectionRisk(username: String) = {
        val query = "SELECT * FROM users WHERE name = " + username
    }

    def testInfiniteLoop() = {
        while (true) {
            val a = 1
        }
    }

    def testLargeFileRead(file: Any) = {
        // We will fake it to match \.readlines\(
        val buffer = file.readlines()
    }

    def testNPlusOne() = {
        // N+1 Query Pattern
        for (item <- 1 to 10) {
            db.query("SELECT * FROM table")
        }
    }

    def testMagicNumber() = {
        val a = 849302
    }

    // TODO: Need to refactor this class

    def testHardcodedPath() = {
        val path = "C:\\Users\\admin\\file.txt"
    }

    def testDebuggingArtifact() = {
        print("Debugging process")
    }
}
