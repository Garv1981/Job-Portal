package com.job_portal.notification_service.listener;

//public class JobAppliedListener {
//}

import com.job_portal.notification_service.dto.JobAppliedEvent;
import com.job_portal.notification_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JobAppliedListener {

    private final EmailService emailService;

    @KafkaListener(topics = "job.applied")
    public void consume(JobAppliedEvent event) {

        System.out.println("Notification received: " + event);

//        String message = String.format("""
//                Dear %s,
//
//                🎉 Your application has been submitted!
//
//                Job: %s
//                Company: %s
//
//                Best regards,
//                Job Portal
//                """,
//                event.getUserName(),
//                event.getJobTitle(),
//                event.getCompany()
//        );
//
//        emailService.sendEmail(event.getEmail(), message);

        String template = """
<!DOCTYPE html>
<html>
<body style="margin:0; padding:0; background:#edf2f7; font-family:Segoe UI, Arial, sans-serif;">

<table width="100%" cellpadding="0" cellspacing="0" style="padding:40px 0;">
  <tr>
    <td align="center">

      <table width="620" cellpadding="0" cellspacing="0" style="background:#ffffff; border-radius:16px; overflow:hidden; box-shadow:0 10px 30px rgba(0,0,0,0.08);">

        <!-- Gradient top bar -->
        <tr>
          <td style="background:linear-gradient(90deg,#4f46e5,#06b6d4); height:6px;"></td>
        </tr>

        <!-- Header -->
        <tr>
          <td style="padding:20px 30px; border-bottom:1px solid #e5e7eb;">
            <table width="100%">
              <tr>
                <td>
                  <img src="https://upload.wikimedia.org/wikipedia/commons/9/9d/Capgemini_Logo.png" style="height:26px;">
                </td>
                <td align="right" style="font-size:12px; color:#9ca3af;">
                  Job Portal
                </td>
              </tr>
            </table>
          </td>
        </tr>

        <!-- Body -->
        <tr>
          <td style="padding:35px 40px; color:#1f2937;">

            <div style="text-align:center;">
              <div style="font-size:42px;">🎉</div>
              <h2 style="margin:10px 0;">Application Submitted</h2>
              <p style="color:#6b7280; font-size:14px;">You're one step closer 🚀</p>
            </div>

            <p style="margin-top:30px;">Hi <b>{{name}}</b>,</p>

            <p>
              Your application for 
              <span style="color:#4f46e5; font-weight:600;">{{job}}</span> at 
              <span style="color:#06b6d4; font-weight:600;">{{company}}</span>
              has been successfully submitted.
            </p>

            <!-- Card -->
            <table width="100%" style="margin-top:25px; border:1px solid #e5e7eb; border-radius:10px;">
              <tr>
                <td style="padding:18px;">
                  <p style="margin:0; font-size:13px; color:#9ca3af;">Role</p>
                  <p style="margin:5px 0 10px; font-weight:600;">{{job}}</p>

                  <p style="margin:0; font-size:13px; color:#9ca3af;">Company</p>
                  <p style="margin:5px 0;">{{company}}</p>
                </td>
              </tr>
            </table>

            <!-- Button -->
            <table align="center" style="margin-top:30px;">
              <tr>
                <td style="background:#4f46e5; border-radius:8px;">
                  <a href="https://ums.lpu.in/lpuums/"
                     target="_blank"
                     style="display:inline-block; padding:14px 30px; color:white; text-decoration:none; font-weight:600;">
                     View Application →
                  </a>
                </td>
              </tr>
            </table>

            <p style="margin-top:35px; color:#6b7280;">
              We will notify you once your application is reviewed.
            </p>

            <p style="margin-top:25px;">
              Regards,<br/>
              <b>Job Portal Team</b>
            </p>

          </td>
        </tr>

        <!-- Footer -->
        <tr>
          <td style="background:#f9fafb; text-align:center; padding:18px; font-size:12px; color:#9ca3af;">
            © 2026 Job Portal • Built with ❤️
          </td>
        </tr>

      </table>

    </td>
  </tr>
</table>

</body>
</html>
""";

        // ✅ SAFE REPLACEMENT
        String html = template
                .replace("{{name}}", event.getUserName())
                .replace("{{job}}", event.getJobTitle())
                .replace("{{company}}", event.getCompany());

        emailService.sendEmail(event.getEmail(), html);

    }

//    @KafkaListener(topics = "job.applied")
//    public void consume(String message) {
//        System.out.println("RAW MESSAGE: " + message);
//    }
}