rootProject.name = "xatakar"

include(
    "common",
    "schemas",
    "services:transaction-ingestion",
    "flink-jobs:fraud-detection",
)
