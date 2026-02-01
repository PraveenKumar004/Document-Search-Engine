package com.example.filemanager.data;

import java.util.*;

public class CategoryKeywordData {

    public static final Map<String, List<String>> DATA = Map.ofEntries(

        // 🧑‍💼 Career & HR
        Map.entry("Resume / CV", List.of(
                "resume","curriculum vitae","professional summary","career objective",
                "technical skills","work experience","education details",
                "projects","certifications","profile","key achievements"
        )),

        Map.entry("Cover Letter", List.of(
                "cover letter","dear hiring manager","dear sir","dear madam",
                "i am writing to apply","position applied for",
                "my application","thank you for considering","sincerely"
        )),

        Map.entry("Offer Letter", List.of(
                "offer letter","employment offer","we are pleased to offer",
                "joining date","ctc","compensation structure",
                "designation","salary package","terms of offer"
        )),

        Map.entry("Experience Letter", List.of(
                "experience letter","this is to certify","worked as",
                "employment period","designation","organization name",
                "tenure","roles and responsibilities"
        )),

        Map.entry("Internship Certificate", List.of(
                "internship certificate","industrial training",
                "internship duration","training period",
                "project undertaken","completion of internship"
        )),

        Map.entry("Appointment Letter", List.of(
                "appointment letter","appointed as",
                "terms of employment","date of appointment",
                "designation","reporting manager","company policies"
        )),

        Map.entry("Relieving Letter", List.of(
                "relieving letter","relieved from services",
                "last working day","resignation accepted",
                "handover completed","no dues"
        )),

        Map.entry("Performance Appraisal", List.of(
                "performance appraisal","annual review",
                "performance evaluation","rating scale",
                "key performance indicators","performance review"
        )),

        // 💼 Finance & Business
        Map.entry("Invoice", List.of(
                "invoice","invoice number","bill to","billing address",
                "gst","hsn code","subtotal","total amount",
                "amount due","tax details"
        )),

        Map.entry("Receipt", List.of(
                "receipt","payment received","amount received",
                "mode of payment","transaction id",
                "receipt number","thank you for payment"
        )),

        Map.entry("Purchase Order", List.of(
                "purchase order","po number","order date",
                "supplier details","item description",
                "quantity","unit price","delivery date"
        )),

        Map.entry("Bank Statement", List.of(
                "bank statement","account statement","account number",
                "opening balance","closing balance",
                "debit","credit","transaction details"
        )),

        Map.entry("Tax Document", List.of(
                "income tax","tax return","itr",
                "assessment year","pan number",
                "taxable income","total tax","deductions"
        )),

        Map.entry("Salary Slip / Payslip", List.of(
                "salary slip","payslip","employee id",
                "basic pay","hra","gross salary",
                "total deductions","net pay"
        )),

        Map.entry("Financial Report", List.of(
                "financial report","annual report",
                "balance sheet","profit and loss statement",
                "cash flow","revenue","expenses","financial year"
        )),

        Map.entry("Expense Report", List.of(
                "expense report","expense statement",
                "travel expenses","food expenses",
                "reimbursement claim","approved expenses","total expenses"
        )),

        // 🏢 Corporate & Office
        Map.entry("Business Proposal", List.of(
                "business proposal","proposal document",
                "proposed solution","scope of work",
                "objectives","timeline","cost estimate"
        )),

        Map.entry("Project Report", List.of(
                "project report","project title","project overview",
                "problem statement","methodology",
                "implementation details","results","conclusion"
        )),

        Map.entry("Meeting Minutes", List.of(
                "minutes of meeting","mom","meeting agenda",
                "discussion points","decisions taken",
                "action items","attendees list"
        )),

        Map.entry("Company Policy", List.of(
                "company policy","organizational policy",
                "code of conduct","hr policy",
                "leave policy","workplace guidelines"
        )),

        Map.entry("Internal Memo", List.of(
                "internal memo","office memorandum",
                "for internal circulation",
                "from","to","subject","effective immediately"
        )),

        Map.entry("Presentation / PPT", List.of(
                "presentation","slide deck",
                "agenda","introduction slide",
                "key points","summary","conclusion slide"
        )),

        Map.entry("Business Contract", List.of(
                "business contract","service agreement",
                "terms and conditions","parties involved",
                "scope of agreement","effective date","termination clause"
        )),

        // 🎓 Education & Academic
        Map.entry("Academic Certificate", List.of(
                "academic certificate","degree certificate",
                "certificate of completion",
                "university name","academic year","date of issue"
        )),

        Map.entry("Marksheet / Transcript", List.of(
                "marksheet","academic transcript",
                "semester wise marks","subject code",
                "grades","cgpa","result status"
        )),

        Map.entry("Research Paper", List.of(
                "research paper","abstract",
                "literature review","research methodology",
                "experimental results","analysis","references"
        )),

        Map.entry("Assignment", List.of(
                "assignment","submitted by",
                "roll number","course title",
                "assignment topic","submission date"
        )),

        Map.entry("Thesis / Dissertation", List.of(
                "thesis","dissertation",
                "doctoral research","research objectives",
                "supervisor name","chapters","bibliography"
        )),

        Map.entry("Lecture Notes", List.of(
                "lecture notes","unit wise notes",
                "topics covered","key concepts",
                "examples","definitions"
        )),

        Map.entry("Study Notes", List.of(
                "study notes","revision notes",
                "important questions","key points",
                "short notes","exam preparation"
        )),

        Map.entry("Question Paper", List.of(
                "question paper","time allowed",
                "maximum marks","instructions to candidates",
                "section a","section b","answer any"
        )),

        Map.entry("Answer Sheet", List.of(
                "answer sheet","answer script",
                "exam answers","roll number",
                "evaluated by","marks awarded"
        )),

        Map.entry("Syllabus", List.of(
                "syllabus","course syllabus",
                "course objectives","course outcomes",
                "units","topics covered","reference books"
        )),

        Map.entry("Lab Record / Practical File", List.of(
                "lab record","practical file",
                "experiment number","aim",
                "procedure","observations","result"
        )),

        Map.entry("Course Material", List.of(
                "course material","study material",
                "learning resources","modules",
                "reference materials","course content"
        )),

        // 🧾 Certification (NEW)
        Map.entry("Professional Certification", List.of(
                "professional certification","certified professional",
                "issued by","certificate id",
                "valid till","credential verification"
        )),

        Map.entry("Skill Certification", List.of(
                "skill certification","certified in",
                "skill assessment","competency level",
                "certification authority","credential"
        )),

        Map.entry("Online Course Certificate", List.of(
                "online course","course completion certificate",
                "successfully completed","online learning platform",
                "course duration","certificate of completion"
        )),

        // ⚖️ Legal & Official
        Map.entry("Legal Agreement", List.of(
                "legal agreement","agreement deed",
                "terms","conditions","clauses",
                "jurisdiction","party details"
        )),

        Map.entry("Affidavit", List.of(
                "affidavit","sworn statement",
                "solemnly affirm","hereby declare",
                "notary public","oath"
        )),

        Map.entry("Government ID Document", List.of(
                "government of india","identity proof",
                "aadhaar card","passport number",
                "date of birth","address"
        )),

        Map.entry("Court Notice", List.of(
                "court notice","legal notice",
                "case number","summons",
                "hearing date","court of law"
        )),

        Map.entry("Authorization Letter", List.of(
                "authorization letter","hereby authorize",
                "on behalf of","authorized signatory",
                "valid till","signature"
        )),

        Map.entry("Compliance Document", List.of(
                "compliance document","regulatory compliance",
                "audit report","standards compliance",
                "policy adherence","statutory requirements"
        )),

        // 🛠️ Technical & IT
        Map.entry("Source Code Documentation", List.of(
                "source code documentation","code structure",
                "class diagram","method description",
                "modules","implementation details"
        )),

        Map.entry("API Documentation", List.of(
                "api documentation","api reference",
                "endpoint url","http method",
                "request payload","response format","status codes"
        )),

        Map.entry("User Manual", List.of(
                "user manual","user guide",
                "installation steps","system requirements",
                "how to use","troubleshooting"
        )),

        Map.entry("System Design Document", List.of(
                "system design document","system architecture",
                "high level design","low level design",
                "uml diagrams","data flow diagram"
        )),

        Map.entry("Bug Report", List.of(
                "bug report","issue description",
                "steps to reproduce","expected result",
                "actual result","severity level"
        )),

        // 📢 General
        Map.entry("Notice / Circular", List.of(
                "notice","official notice",
                "circular","announcement",
                "hereby informed","effective from"
        )),

        Map.entry("Email / Email Attachment", List.of(
                "from","to","cc",
                "subject line","dear",
                "regards","attached file"
        )),

        Map.entry("Newsletter", List.of(
                "newsletter","monthly newsletter",
                "edition","highlights",
                "updates","community news"
        )),

        Map.entry("Miscellaneous Document", List.of(
                "general information","additional details",
                "reference document","miscellaneous",
                "supporting document"
        ))
    );

    //  TOTAL NUMBER OF CATEGORIES = 53
}
