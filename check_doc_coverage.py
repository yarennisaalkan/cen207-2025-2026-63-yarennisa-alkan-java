import sys
import os

lcov_path = "Pmanagement-app/target/site/coverxygen/lcov.info"
output_file = "coverage_result.txt"

if not os.path.exists(lcov_path):
    with open(output_file, "w") as f:
        f.write(f"File not found: {lcov_path}")
    sys.exit(1)

current_file = "unknown"
uncovered_count = 0
total_lines = 0
uncovered_details = []

with open(lcov_path, "r") as f:
    for line in f:
        line = line.strip()
        if line.startswith("SF:"):
            current_file = line[3:]
        elif line.startswith("DA:"):
            parts = line[3:].split(",")
            if len(parts) >= 2:
                total_lines += 1
                if parts[1] == "0":
                    uncovered_details.append(f"UNCOVERED: {current_file} Line {parts[0]}")
                    uncovered_count += 1

with open(output_file, "w") as f:
    for detail in uncovered_details:
        f.write(detail + "\n")
    f.write(f"\nTotal instrumented lines: {total_lines}\n")
    f.write(f"Total uncovered lines: {uncovered_count}\n")
    if total_lines > 0:
        f.write(f"Coverage: {100.0 * (total_lines - uncovered_count) / total_lines:.2f}%\n")
