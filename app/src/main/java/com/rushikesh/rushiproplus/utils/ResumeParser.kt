package com.rushikesh.rushiproplus.utils

data class ExtractedResume(
    val name: String,
    val email: String,
    val phone: String,
    val education: String,
    val experience: String,
    val skills: String,
    val designation: String
)

object ResumeParser {

    fun parseResume(text: String): ExtractedResume {
        return ExtractedResume(
            name = extractName(text),
            email = extractEmail(text),
            phone = extractPhone(text),
            education = extractEducation(text),
            experience = extractExperience(text),
            skills = extractSkills(text),
            designation = extractDesignation(text)
        )
    }

    fun extractEmail(text: String): String {
        val regex = Regex("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}")
        return regex.find(text)?.value ?: ""
    }

    fun extractPhone(text: String): String {
        // Indian phone formats: +91 XXXXXXXXXX, 91XXXXXXXXXX, 0XXXXXXXXXX, XXXXXXXXXX
        val patterns = listOf(
            Regex("(?:\\+91|91)?[\\s\\-]?[6-9]\\d{9}"),
            Regex("0[6-9]\\d{9}"),
            Regex("[6-9]\\d{9}")
        )
        for (pattern in patterns) {
            val match = pattern.find(text)
            if (match != null) return match.value.replace(Regex("[\\s\\-]"), "")
        }
        return ""
    }

    fun extractName(text: String): String {
        val lines = text.trim().lines()
        for (line in lines) {
            val cleaned = line.trim()
            if (cleaned.isNotBlank()
                && cleaned.length in 3..60
                && !cleaned.contains("@")
                && !cleaned.contains("http")
                && !Regex("\\d{5,}").containsMatchIn(cleaned)
            ) {
                return cleaned
            }
        }
        return ""
    }

    fun extractEducation(text: String): String {
        val patterns = listOf(
            Regex("(?i)(B\\.?Tech|B\\.?E\\.?|Bachelor\\s+of\\s+\\w+|B\\.?Sc\\.?|B\\.?Com\\.?|BBA|B\\.?A\\.?)\\b[^\\n]{0,60}"),
            Regex("(?i)(M\\.?Tech|M\\.?E\\.?|Master\\s+of\\s+\\w+|M\\.?Sc\\.?|M\\.?Com\\.?|MBA|M\\.?A\\.?)\\b[^\\n]{0,60}"),
            Regex("(?i)(Ph\\.?D|Doctorate)\\b[^\\n]{0,60}"),
            Regex("(?i)(CA|CMA|CS|ICAI|Chartered\\s+Accountant)\\b[^\\n]{0,60}"),
            Regex("(?i)(10th|12th|SSC|HSC|Diploma|ITI|Polytechnic)[^\\n]{0,60}")
        )
        val results = mutableListOf<String>()
        for (pattern in patterns) {
            pattern.find(text)?.value?.trim()?.let { results.add(it) }
        }
        return results.joinToString("; ").take(200).ifBlank { "" }
    }

    fun extractExperience(text: String): String {
        val patterns = listOf(
            Regex("(?i)(\\d+\\.?\\d*)\\s*\\+?\\s*years?\\s+(?:of\\s+)?(?:work\\s+)?experience"),
            Regex("(?i)experience[:\\s]+(\\d+\\.?\\d*)\\s*\\+?\\s*years?"),
            Regex("(?i)(\\d+\\.?\\d*)\\s*\\+?\\s*years?\\s+(?:in|at|with)"),
            Regex("(?i)(fresher|fresh\\s+graduate|0\\s+years)")
        )
        for (pattern in patterns) {
            val match = pattern.find(text)
            if (match != null) return match.value.trim()
        }
        return ""
    }

    fun extractSkills(text: String): String {
        val techSkills = listOf(
            // Programming
            "Java", "Python", "Kotlin", "Swift", "C\\+\\+", "C#", "JavaScript", "TypeScript",
            "PHP", "Ruby", "Go", "Rust", "Scala", "R",
            // Web
            "React", "Angular", "Vue\\.?js", "Node\\.?js", "HTML", "CSS", "Spring",
            // Mobile
            "Android", "iOS", "Flutter", "React Native",
            // Database
            "MySQL", "PostgreSQL", "MongoDB", "SQLite", "Oracle", "SQL Server",
            // Cloud
            "AWS", "Azure", "GCP", "Docker", "Kubernetes",
            // Finance / Accounting
            "Tally", "Tally ERP", "QuickBooks", "SAP", "Excel", "MS Office",
            "GST", "TDS", "Income Tax", "Accounting", "Bookkeeping", "Auditing",
            "Financial Analysis", "IFRS", "GAAP",
            // HR
            "Recruitment", "Payroll", "HRMS", "Talent Acquisition",
            // Others
            "Git", "Linux", "Agile", "Scrum", "JIRA", "Power BI", "Tableau"
        )
        val found = mutableListOf<String>()
        for (skill in techSkills) {
            if (Regex("(?i)\\b$skill\\b").containsMatchIn(text)) {
                found.add(skill.replace("\\", "").replace("\\+\\+", "++"))
            }
        }
        return found.joinToString(", ").ifBlank { "" }
    }

    fun extractDesignation(text: String): String {
        val designations = listOf(
            "Software Engineer", "Senior Software Engineer", "Lead Engineer",
            "Android Developer", "iOS Developer", "Full Stack Developer",
            "Frontend Developer", "Backend Developer", "DevOps Engineer",
            "Data Scientist", "Data Analyst", "Machine Learning Engineer",
            "Chartered Accountant", "CA", "Cost Accountant", "CMA",
            "Accountant", "Senior Accountant", "Assistant Accountant",
            "Finance Manager", "Financial Analyst", "Accounts Manager",
            "HR Manager", "HR Executive", "Recruiter", "Talent Acquisition",
            "Project Manager", "Product Manager", "Business Analyst",
            "Sales Manager", "Marketing Manager", "Operations Manager",
            "Manager", "Director", "Vice President", "VP", "CEO", "CFO", "CTO",
            "Intern", "Trainee", "Fresher"
        )
        for (designation in designations) {
            if (Regex("(?i)\\b${Regex.escape(designation)}\\b").containsMatchIn(text)) {
                return designation
            }
        }
        return ""
    }
}
