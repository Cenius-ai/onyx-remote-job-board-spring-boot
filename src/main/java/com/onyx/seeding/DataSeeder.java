package com.onyx.seeding;

import com.onyx.model.Job;
import com.onyx.repository.JobRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private final JobRepository jobRepository;

    public DataSeeder(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public void run(String... args) {
        if (jobRepository.count() > 0) {
            log.info("Database already seeded ({} jobs present). Skipping.", jobRepository.count());
            return;
        }

        log.info("Seeding demo job listings...");

        List<Job> jobs = List.of(
            new Job("Senior Backend Engineer", "RemoteBase", "Remote, Worldwide",
                "Join RemoteBase as a Senior Backend Engineer and help build the next generation of distributed workforce tools. You will design and implement scalable APIs, optimize database performance, and mentor junior engineers.\n\n"
                + "Our backend stack is built on Java and Spring Boot, with PostgreSQL as our primary datastore and Redis for caching. We deploy on AWS using Kubernetes and practice continuous delivery.\n\n"
                + "You will work closely with product and frontend teams to deliver features that impact thousands of remote workers daily. We value clean code, thorough testing, and collaborative code review.\n\n"
                + "This is a fully remote position with flexible hours. We offer competitive compensation, equity, a home office stipend, and an annual learning budget.",
                "Java, Spring Boot, PostgreSQL, AWS, Redis, Kubernetes",
                LocalDate.now().minusDays(2), true),

            new Job("Frontend Developer", "PixelCraft", "Remote, US",
                "PixelCraft is seeking a creative Frontend Developer to build beautiful, performant user interfaces for our design collaboration platform. You will translate Figma designs into pixel-perfect React components and optimize for accessibility and performance.\n\n"
                + "Our frontend uses React 18 with TypeScript, powered by Next.js for server-side rendering. We use CSS Modules for styling and React Testing Library for ensuring quality.\n\n"
                + "You will own features from design handoff through production deployment, working alongside designers and backend engineers in a supportive, async-first culture.\n\n"
                + "Benefits include 4-day work weeks (optional), full health coverage, and an annual company retreat.",
                "React, TypeScript, Next.js, CSS, Jest, Storybook",
                LocalDate.now().minusDays(5), true),

            new Job("DevOps Engineer", "CloudNine", "Remote, Europe",
                "CloudNine is looking for a DevOps Engineer to strengthen our infrastructure team. You will manage and improve our CI/CD pipelines, automate deployments, and ensure high availability across our multi-region cloud environment.\n\n"
                + "Our infrastructure is defined entirely as code using Terraform, deployed on AWS. We run Kubernetes clusters for orchestration and use Prometheus and Grafana for observability.\n\n"
                + "You'll work on improving developer experience, reducing deployment friction, and maintaining our 99.95% uptime SLA. The role involves rotating on-call duty (compensated additionally).\n\n"
                + "We are a remote-first company with team members across 12 countries. We provide a generous equipment budget and co-working space stipend.",
                "Kubernetes, Terraform, AWS, Docker, Prometheus, CI/CD",
                LocalDate.now().minusDays(7), true),

            new Job("Full Stack Developer", "StackFlow", "Remote, Worldwide",
                "StackFlow is hiring a Full Stack Developer to work on our developer productivity platform. You'll build features across the entire stack — from database schema design to polished UI components.\n\n"
                + "Our backend is Python (FastAPI) with PostgreSQL, and our frontend is React with TypeScript. We use Redis for caching and WebSocket connections for real-time features.\n\n"
                + "You should be comfortable switching contexts between frontend and backend work. We practice pair programming regularly and value knowledge sharing across the team.\n\n"
                + "Perks include unlimited PTO (we actually mean it), equity, and a strong emphasis on work-life balance.",
                "Python, React, PostgreSQL, TypeScript, Redis, Docker",
                LocalDate.now().minusDays(1), true),

            new Job("Machine Learning Engineer", "DataMind", "Remote, US/Canada",
                "DataMind is searching for a Machine Learning Engineer to develop and deploy production ML models that power our analytics platform. You'll work on recommendation systems, anomaly detection, and natural language processing features.\n\n"
                + "Our ML stack is Python-based with PyTorch for model training and ONNX for inference optimization. We use MLflow for experiment tracking and deploy models as microservices.\n\n"
                + "You will collaborate with data scientists to productionize research models and with platform engineers to build robust ML infrastructure. Strong software engineering fundamentals are essential.\n\n"
                + "We offer competitive compensation, conference attendance budget, and dedicated research time every sprint.",
                "Python, PyTorch, TensorFlow, ML, AWS, Docker",
                LocalDate.now().minusDays(3), true),

            new Job("React Native Developer", "AppForge", "Remote, Americas",
                "AppForge is seeking a React Native Developer to build and maintain our cross-platform mobile application used by thousands of field service technicians.\n\n"
                + "You'll work on offline-first features, real-time synchronization, and a smooth native-feeling UI. Our app uses React Native with TypeScript, Expo for build management, and a custom Node.js backend.\n\n"
                + "Experience with native modules (both iOS and Android) is a plus, as you'll occasionally need to bridge native functionality. We release every two weeks and use feature flags extensively.\n\n"
                + "Benefits include flexible hours, health and dental coverage, and equity in a rapidly growing startup.",
                "React Native, TypeScript, iOS, Android, Node.js, GraphQL",
                LocalDate.now().minusDays(10), true),

            new Job("Security Engineer", "CipherLock", "Remote, Worldwide",
                "CipherLock is looking for a Security Engineer to help protect our zero-trust access platform. You will conduct penetration tests, review architecture for vulnerabilities, and build security tooling for our engineering organization.\n\n"
                + "You'll own our bug bounty program, perform threat modeling for new features, and participate in incident response when needed. We value proactive security research and encourage publishing findings.\n\n"
                + "Our stack includes Python, Go, and Rust. Experience with cloud security (AWS/GCP) and familiarity with compliance frameworks (SOC 2, ISO 27001) are strong pluses.\n\n"
                + "We offer above-market compensation, fully remote work, and a generous security conference and training budget.",
                "Security, Python, AWS, Penetration Testing, Go, Cloud Security",
                LocalDate.now().minusDays(14), true),

            new Job("Data Engineer", "PipelineX", "Remote, Europe",
                "PipelineX needs a Data Engineer to design and maintain the data pipelines that power our business intelligence platform. You'll build ETL/ELT processes, manage our data warehouse, and ensure data quality across all sources.\n\n"
                + "Our data stack includes Apache Spark for distributed processing, Airflow for orchestration, and dbt for transformations. We store data in a data lake on S3 with a Redshift warehouse for analytics.\n\n"
                + "You'll work closely with analytics engineers and data scientists to make data accessible and reliable. We value documentation and treat data as a product.\n\n"
                + "Benefits include 30 days PTO, a learning budget, and the freedom to work from anywhere in European time zones.",
                "Spark, Python, SQL, Airflow, dbt, AWS",
                LocalDate.now().minusDays(6), true),

            new Job("Platform Engineer", "InfraWorks", "Remote, US",
                "InfraWorks is hiring a Platform Engineer to build internal developer platforms that empower our product teams. You'll design self-service infrastructure, standardize deployment patterns, and champion platform engineering best practices.\n\n"
                + "Our platform uses Go for backend services, Kubernetes for orchestration, and Terraform for infrastructure provisioning. We're building a Golden Path experience with Backstage as our developer portal.\n\n"
                + "You'll work on CI/CD optimization, service mesh adoption, and cost management tooling. The role requires strong systems thinking and a product mindset applied to internal platforms.\n\n"
                + "We offer competitive salary, equity, and the opportunity to shape how 200+ engineers build and ship software.",
                "Go, Kubernetes, Terraform, gRPC, Docker, Backstage",
                LocalDate.now().minusDays(4), true),

            new Job("QA Automation Engineer", "TestGuard", "Remote, Worldwide",
                "TestGuard is seeking a QA Automation Engineer to build and maintain our test automation framework. You'll write automated tests for our web application, API services, and mobile apps, ensuring releases are high quality and regression-free.\n\n"
                + "Our automation stack uses Selenium WebDriver with Java for UI tests, RestAssured for API testing, and we integrate everything into our Jenkins CI/CD pipelines.\n\n"
                + "You'll define test strategies for new features, mentor developers on testing practices, and continuously improve our test infrastructure. We believe quality is a team responsibility.\n\n"
                + "We offer remote-first culture, flexible scheduling, and a focus on sustainable pace — no death marches here.",
                "Selenium, Java, CI/CD, TestNG, REST Assured, Jenkins",
                LocalDate.now().minusDays(8), true),

            new Job("Backend Developer (Go)", "StreamLine", "Remote, Americas",
                "StreamLine is looking for a Go Backend Developer to work on our video streaming infrastructure. You'll build high-throughput services that process and deliver video content to millions of viewers worldwide.\n\n"
                + "Our backend is written in Go with gRPC for service-to-service communication. We use PostgreSQL for persistent storage, Redis for caching, and Kafka for event streaming.\n\n"
                + "Performance is critical — you'll profile and optimize hot paths, design for horizontal scalability, and participate in chaos engineering exercises to validate system resilience.\n\n"
                + "We offer competitive compensation, comprehensive benefits, and the chance to work on challenging distributed systems problems at scale.",
                "Go, gRPC, PostgreSQL, Redis, Kafka, Microservices",
                LocalDate.now().minusDays(12), true),

            new Job("Cloud Architect", "SkyBridge", "Remote, Europe",
                "SkyBridge is seeking a Cloud Architect to lead our cloud strategy and migration efforts. You'll design multi-cloud architectures, guide engineering teams on cloud-native patterns, and ensure cost efficiency across our infrastructure.\n\n"
                + "You'll work with AWS and Azure, leveraging managed services where appropriate and building custom solutions where needed. Experience with landing zones, networking architecture, and identity management is required.\n\n"
                + "This is a senior technical leadership role — you'll influence architecture decisions across the organization, mentor engineers, and represent infrastructure in leadership discussions.\n\n"
                + "Benefits include executive-level compensation, full autonomy, and the ability to shape the technical direction of a growing company.",
                "AWS, Azure, Terraform, Architecture, Kubernetes, Networking",
                LocalDate.now().minusDays(9), true),

            new Job("iOS Developer", "SwiftUI Labs", "Remote, US",
                "SwiftUI Labs is hiring an iOS Developer to build the next version of our health and fitness tracking app. You'll work primarily in Swift and SwiftUI, creating fluid animations and a delightful user experience.\n\n"
                + "Our app integrates with HealthKit, WatchKit, and Core Bluetooth for device connectivity. We use Combine for reactive programming and follow MVVM architecture with SwiftUI throughout.\n\n"
                + "You'll collaborate with our design team to implement pixel-perfect interfaces and with our backend team on API design. We ship every week and value fast iteration with quality guardrails.\n\n"
                + "We offer competitive pay, Apple hardware refresh program, and a fitness stipend.",
                "Swift, SwiftUI, iOS, Combine, Xcode, HealthKit",
                LocalDate.now().minusDays(15), false), // hybrid role — not fully remote

            new Job("Site Reliability Engineer", "UpTime", "Remote, Worldwide",
                "UpTime is looking for a Site Reliability Engineer to ensure our SaaS platform remains fast, reliable, and scalable. You'll split your time between operational work and engineering projects that reduce toil.\n\n"
                + "Our infrastructure runs on Kubernetes across multiple AWS regions. We use Prometheus and Grafana for monitoring, PagerDuty for alerting, and Go for building internal tooling and automation.\n\n"
                + "You'll participate in incident response, conduct blameless postmortems, and drive reliability improvements across engineering teams. We practice error-budget-based decision making.\n\n"
                + "We offer fully remote work, competitive salary, and a strong emphasis on work-life balance — on-call rotations are compensated and designed to be sustainable.",
                "Linux, Kubernetes, Prometheus, Go, AWS, Terraform",
                LocalDate.now().minusDays(11), true),

            new Job("Technical Writer", "DocuCraft", "Remote, Worldwide",
                "DocuCraft is searching for a Technical Writer to create and maintain developer documentation for our API platform. You'll write guides, API references, and tutorials that help developers integrate with our services quickly.\n\n"
                + "You'll work directly with engineering teams to understand new features, test APIs as you document them, and continuously improve our documentation site. We use a docs-as-code workflow with Markdown and static site generation.\n\n"
                + "Strong writing skills are essential, but so is technical curiosity — you should enjoy digging into how things work and explaining complex concepts clearly. Experience with REST APIs and SDK documentation is a plus.\n\n"
                + "We offer flexible hours, fully remote work, and a culture that values clear communication and thoughtful prose.",
                "Technical Writing, API Documentation, Markdown, OpenAPI, Git, Developer Experience",
                LocalDate.now().minusDays(1), true)
        );

        jobRepository.saveAll(jobs);
        log.info("Seeded {} job listings successfully.", jobs.size());
    }
}
