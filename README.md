# Hospital Decision Support System

A comprehensive Data Engineering and Business Intelligence project that processes and transforms over 5.3 million medical records using the Synthea™ dataset (simulating the healthcare population of Massachusetts). This pipeline uses Talend for ETL (Extract, Transform, Load) operations and Power BI to deliver interactive, decision-making dashboards for clinical and financial analytics.

**Project:** (5IIR - EMSI)  
**Author:** Houda Bennani 
**School:** EMSI

---

## What is this?

- **Input:** 8 CSV files with healthcare data (patients, encounters, conditions, procedures, medications, organizations, providers, payers)
- **Processing:** 10 Talend ETL jobs that clean, transform, and aggregate the data
- **Output:** CSV files optimized for Power BI visualization
- **Result:** Interactive dashboards showing financial and clinical analytics

---

## Tech Stack

- Talend Open Studio 8.0.1 (ETL processing)
- Power BI Desktop (data visualization)
- CSV files (data storage)
- Java (Talend routines)

---

## Quick Setup

### 1. Install Requirements

- Talend Open Studio 8.0.1
- Power BI Desktop
- Java 11 or higher

### 2. Import Talend Project

```
Talend → File → Import → Existing Projects → Select ./talend/
```

### 3. Configure File Paths

Edit `talend/src/main/context/dev.properties`:
```
SOURCE_DATA=./data/samples/
OUTPUT_DATA=./output/
```

### 4. Run ETL Jobs (in order)

1. Job_Preparation_PowerBI
2. Job_01_Dimensions
3. Job_ETL_Patients
4. Job_ETL_Organizations
5. Job_ETL_Providers
6. Job_Dim_Payers
7. Job_ETL_Encounters
8. Job_ETL_Conditions
9. Job_ETL_Procedures
10. Job_ETL_Medications

Output files appear in `./output/`

### 5. Open Power BI Dashboard

```
Power BI → File → Open → ./powerbi/pfa_5IIR_projet_hospitalier_houda.pbit
```

Click Refresh to load the data

---

## Project Structure

```
data/samples/              → Source CSV files (5.3M records)
talend/                    → Talend ETL project
powerbi/                   → Power BI template
docs/                      → Documentation
LICENSE.txt & README.md    → This file
```

---

## ETL Processing

| Job | Input Records | Output |
|-----|---|---|---|
| Job_ETL_Patients | 15,591 | dim_patients.csv | 
| Job_ETL_Encounters | 1.3M | fact_encounters.csv | 
| Job_ETL_Conditions | 871K | fact_conditions.csv | 
| Job_ETL_Procedures | 2.4M | fact_procedures.csv | 
| Job_ETL_Medications | 1.5M | fact_medications.csv | 
| Job_ETL_Organizations | 6,795 | dim_organizations.csv | 
| Job_ETL_Providers | 38,842 | dim_providers.csv | 
| Job_Dim_Payers | 10 | dim_payers.csv | 



---

## Data Flow

```
CSV Files (data/samples/)
    ↓
Talend ETL Jobs (Processing)
    ↓
CSV Output Files (output/)
    ↓
Power BI (Visualization)
```

---

## Key Features

- ✓ 5.3M healthcare records processed
- ✓ Star schema design (dimensions + facts)
- ✓ 25+ analytics KPIs in Power BI
- ✓ Automated data validation
- ✓ Clean CSV output format

---

## Troubleshooting

**Talend won't start?**
- Check Java is installed: `java -version`
- Verify JAVA_HOME environment variable is set

**CSV files not found?**
- Check `SOURCE_DATA` path in context
- Verify files exist in `data/samples/`

**Power BI can't load data?**
- Run ETL jobs first
- Verify CSV files in `output/` folder created
- Click Refresh in Power BI

---

## License

MIT License - See LICENSE.txt

---

*Fifth-year student project - EMSI Engineering School*
