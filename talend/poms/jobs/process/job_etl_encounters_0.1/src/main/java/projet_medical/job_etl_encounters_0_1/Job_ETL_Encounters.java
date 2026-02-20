// ============================================================================
//
// Copyright (c) 2006-2015, Talend SA
//
// Ce code source a été automatiquement généré par_Talend Open Studio for Data Integration
// / Soumis à la Licence Apache, Version 2.0 (la "Licence") ;
// votre utilisation de ce fichier doit respecter les termes de la Licence.
// Vous pouvez obtenir une copie de la Licence sur
// http://www.apache.org/licenses/LICENSE-2.0
// 
// Sauf lorsqu'explicitement prévu par la loi en vigueur ou accepté par écrit, le logiciel
// distribué sous la Licence est distribué "TEL QUEL",
// SANS GARANTIE OU CONDITION D'AUCUNE SORTE, expresse ou implicite.
// Consultez la Licence pour connaître la terminologie spécifique régissant les autorisations et
// les limites prévues par la Licence.

package projet_medical.job_etl_encounters_0_1;

import routines.Numeric;
import routines.DataOperation;
import routines.TalendDataGenerator;
import routines.TalendStringUtil;
import routines.TalendString;
import routines.StringHandling;
import routines.Relational;
import routines.TalendDate;
import routines.Mathematical;
import routines.system.*;
import routines.system.api.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.Comparator;

@SuppressWarnings("unused")

/**
 * Job: Job_ETL_Encounters Purpose: <br>
 * Description: <br>
 * 
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status
 */
public class Job_ETL_Encounters implements TalendJob {

	protected static void logIgnoredError(String message, Throwable cause) {
		System.err.println(message);
		if (cause != null) {
			cause.printStackTrace();
		}

	}

	public final Object obj = new Object();

	// for transmiting parameters purpose
	private Object valueObject = null;

	public Object getValueObject() {
		return this.valueObject;
	}

	public void setValueObject(Object valueObject) {
		this.valueObject = valueObject;
	}

	private final static String defaultCharset = java.nio.charset.Charset.defaultCharset().name();

	private final static String utf8Charset = "UTF-8";

	// contains type for every context property
	public class PropertiesWithType extends java.util.Properties {
		private static final long serialVersionUID = 1L;
		private java.util.Map<String, String> propertyTypes = new java.util.HashMap<>();

		public PropertiesWithType(java.util.Properties properties) {
			super(properties);
		}

		public PropertiesWithType() {
			super();
		}

		public void setContextType(String key, String type) {
			propertyTypes.put(key, type);
		}

		public String getContextType(String key) {
			return propertyTypes.get(key);
		}
	}

	// create and load default properties
	private java.util.Properties defaultProps = new java.util.Properties();

	// create application properties with default
	public class ContextProperties extends PropertiesWithType {

		private static final long serialVersionUID = 1L;

		public ContextProperties(java.util.Properties properties) {
			super(properties);
		}

		public ContextProperties() {
			super();
		}

		public void synchronizeContext() {

		}

		// if the stored or passed value is "<TALEND_NULL>" string, it mean null
		public String getStringValue(String key) {
			String origin_value = this.getProperty(key);
			if (NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY.equals(origin_value)) {
				return null;
			}
			return origin_value;
		}

	}

	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.

	public ContextProperties getContext() {
		return this.context;
	}

	private final String jobVersion = "0.1";
	private final String jobName = "Job_ETL_Encounters";
	private final String projectName = "PROJET_MEDICAL";
	public Integer errorCode = null;
	private String currentComponent = "";

	private final java.util.Map<String, Object> globalMap = new java.util.HashMap<String, Object>();
	private final static java.util.Map<String, Object> junitGlobalMap = new java.util.HashMap<String, Object>();

	private final java.util.Map<String, Long> start_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Long> end_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Boolean> ok_Hash = new java.util.HashMap<String, Boolean>();
	public final java.util.List<String[]> globalBuffer = new java.util.ArrayList<String[]>();

	private RunStat runStat = new RunStat();

	// OSGi DataSource
	private final static String KEY_DB_DATASOURCES = "KEY_DB_DATASOURCES";

	private final static String KEY_DB_DATASOURCES_RAW = "KEY_DB_DATASOURCES_RAW";

	public void setDataSources(java.util.Map<String, javax.sql.DataSource> dataSources) {
		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		for (java.util.Map.Entry<String, javax.sql.DataSource> dataSourceEntry : dataSources.entrySet()) {
			talendDataSources.put(dataSourceEntry.getKey(),
					new routines.system.TalendDataSource(dataSourceEntry.getValue()));
		}
		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	public void setDataSourceReferences(List serviceReferences) throws Exception {

		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		java.util.Map<String, javax.sql.DataSource> dataSources = new java.util.HashMap<String, javax.sql.DataSource>();

		for (java.util.Map.Entry<String, javax.sql.DataSource> entry : BundleUtils
				.getServices(serviceReferences, javax.sql.DataSource.class).entrySet()) {
			dataSources.put(entry.getKey(), entry.getValue());
			talendDataSources.put(entry.getKey(), new routines.system.TalendDataSource(entry.getValue()));
		}

		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	private final java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
	private final java.io.PrintStream errorMessagePS = new java.io.PrintStream(new java.io.BufferedOutputStream(baos));

	public String getExceptionStackTrace() {
		if ("failure".equals(this.getStatus())) {
			errorMessagePS.flush();
			return baos.toString();
		}
		return null;
	}

	private Exception exception;

	public Exception getException() {
		if ("failure".equals(this.getStatus())) {
			return this.exception;
		}
		return null;
	}

	private class TalendException extends Exception {

		private static final long serialVersionUID = 1L;

		private java.util.Map<String, Object> globalMap = null;
		private Exception e = null;
		private String currentComponent = null;
		private String virtualComponentName = null;

		public void setVirtualComponentName(String virtualComponentName) {
			this.virtualComponentName = virtualComponentName;
		}

		private TalendException(Exception e, String errorComponent, final java.util.Map<String, Object> globalMap) {
			this.currentComponent = errorComponent;
			this.globalMap = globalMap;
			this.e = e;
		}

		public Exception getException() {
			return this.e;
		}

		public String getCurrentComponent() {
			return this.currentComponent;
		}

		public String getExceptionCauseMessage(Exception e) {
			Throwable cause = e;
			String message = null;
			int i = 10;
			while (null != cause && 0 < i--) {
				message = cause.getMessage();
				if (null == message) {
					cause = cause.getCause();
				} else {
					break;
				}
			}
			if (null == message) {
				message = e.getClass().getName();
			}
			return message;
		}

		@Override
		public void printStackTrace() {
			if (!(e instanceof TalendException || e instanceof TDieException)) {
				if (virtualComponentName != null && currentComponent.indexOf(virtualComponentName + "_") == 0) {
					globalMap.put(virtualComponentName + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				}
				globalMap.put(currentComponent + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				System.err.println("Exception in component " + currentComponent + " (" + jobName + ")");
			}
			if (!(e instanceof TDieException)) {
				if (e instanceof TalendException) {
					e.printStackTrace();
				} else {
					e.printStackTrace();
					e.printStackTrace(errorMessagePS);
					Job_ETL_Encounters.this.exception = e;
				}
			}
			if (!(e instanceof TalendException)) {
				try {
					for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
						if (m.getName().compareTo(currentComponent + "_error") == 0) {
							m.invoke(Job_ETL_Encounters.this, new Object[] { e, currentComponent, globalMap });
							break;
						}
					}

					if (!(e instanceof TDieException)) {
					}
				} catch (Exception e) {
					this.e.printStackTrace();
				}
			}
		}
	}

	public void tFileInputDelimited_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tUniqRow_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileOutputDelimited_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public static class out_encountersStruct implements routines.system.IPersistableRow<out_encountersStruct> {
		final static byte[] commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters = new byte[0];
		static byte[] commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String Id;

		public String getId() {
			return this.Id;
		}

		public java.util.Date START;

		public java.util.Date getSTART() {
			return this.START;
		}

		public java.util.Date STOP;

		public java.util.Date getSTOP() {
			return this.STOP;
		}

		public String PATIENT;

		public String getPATIENT() {
			return this.PATIENT;
		}

		public String ORGANIZATION;

		public String getORGANIZATION() {
			return this.ORGANIZATION;
		}

		public String PROVIDER;

		public String getPROVIDER() {
			return this.PROVIDER;
		}

		public String PAYER;

		public String getPAYER() {
			return this.PAYER;
		}

		public String ENCOUNTERCLASS;

		public String getENCOUNTERCLASS() {
			return this.ENCOUNTERCLASS;
		}

		public String CODE;

		public String getCODE() {
			return this.CODE;
		}

		public String DESCRIPTION;

		public String getDESCRIPTION() {
			return this.DESCRIPTION;
		}

		public BigDecimal BASE_ENCOUNTER_COST;

		public BigDecimal getBASE_ENCOUNTER_COST() {
			return this.BASE_ENCOUNTER_COST;
		}

		public BigDecimal TOTAL_CLAIM_COST;

		public BigDecimal getTOTAL_CLAIM_COST() {
			return this.TOTAL_CLAIM_COST;
		}

		public BigDecimal PAYER_COVERAGE;

		public BigDecimal getPAYER_COVERAGE() {
			return this.PAYER_COVERAGE;
		}

		public String REASONCODE;

		public String getREASONCODE() {
			return this.REASONCODE;
		}

		public String REASONDESCRIPTION;

		public String getREASONDESCRIPTION() {
			return this.REASONDESCRIPTION;
		}

		public BigDecimal NET_REVENUE;

		public BigDecimal getNET_REVENUE() {
			return this.NET_REVENUE;
		}

		public Long VISIT_DURATION;

		public Long getVISIT_DURATION() {
			return this.VISIT_DURATION;
		}

		public Integer ENCOUNTER_YEAR;

		public Integer getENCOUNTER_YEAR() {
			return this.ENCOUNTER_YEAR;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Id == null) ? 0 : this.Id.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final out_encountersStruct other = (out_encountersStruct) obj;

			if (this.Id == null) {
				if (other.Id != null)
					return false;

			} else if (!this.Id.equals(other.Id))

				return false;

			return true;
		}

		public void copyDataTo(out_encountersStruct other) {

			other.Id = this.Id;
			other.START = this.START;
			other.STOP = this.STOP;
			other.PATIENT = this.PATIENT;
			other.ORGANIZATION = this.ORGANIZATION;
			other.PROVIDER = this.PROVIDER;
			other.PAYER = this.PAYER;
			other.ENCOUNTERCLASS = this.ENCOUNTERCLASS;
			other.CODE = this.CODE;
			other.DESCRIPTION = this.DESCRIPTION;
			other.BASE_ENCOUNTER_COST = this.BASE_ENCOUNTER_COST;
			other.TOTAL_CLAIM_COST = this.TOTAL_CLAIM_COST;
			other.PAYER_COVERAGE = this.PAYER_COVERAGE;
			other.REASONCODE = this.REASONCODE;
			other.REASONDESCRIPTION = this.REASONDESCRIPTION;
			other.NET_REVENUE = this.NET_REVENUE;
			other.VISIT_DURATION = this.VISIT_DURATION;
			other.ENCOUNTER_YEAR = this.ENCOUNTER_YEAR;

		}

		public void copyKeysDataTo(out_encountersStruct other) {

			other.Id = this.Id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length) {
					if (length < 1024 && commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length == 0) {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[1024];
					} else {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length);
				strReturn = new String(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length) {
					if (length < 1024 && commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length == 0) {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[1024];
					} else {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length);
				strReturn = new String(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters) {

				try {

					int length = 0;

					this.Id = readString(dis);

					this.START = readDate(dis);

					this.STOP = readDate(dis);

					this.PATIENT = readString(dis);

					this.ORGANIZATION = readString(dis);

					this.PROVIDER = readString(dis);

					this.PAYER = readString(dis);

					this.ENCOUNTERCLASS = readString(dis);

					this.CODE = readString(dis);

					this.DESCRIPTION = readString(dis);

					this.BASE_ENCOUNTER_COST = (BigDecimal) dis.readObject();

					this.TOTAL_CLAIM_COST = (BigDecimal) dis.readObject();

					this.PAYER_COVERAGE = (BigDecimal) dis.readObject();

					this.REASONCODE = readString(dis);

					this.REASONDESCRIPTION = readString(dis);

					this.NET_REVENUE = (BigDecimal) dis.readObject();

					length = dis.readByte();
					if (length == -1) {
						this.VISIT_DURATION = null;
					} else {
						this.VISIT_DURATION = dis.readLong();
					}

					this.ENCOUNTER_YEAR = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters) {

				try {

					int length = 0;

					this.Id = readString(dis);

					this.START = readDate(dis);

					this.STOP = readDate(dis);

					this.PATIENT = readString(dis);

					this.ORGANIZATION = readString(dis);

					this.PROVIDER = readString(dis);

					this.PAYER = readString(dis);

					this.ENCOUNTERCLASS = readString(dis);

					this.CODE = readString(dis);

					this.DESCRIPTION = readString(dis);

					this.BASE_ENCOUNTER_COST = (BigDecimal) dis.readObject();

					this.TOTAL_CLAIM_COST = (BigDecimal) dis.readObject();

					this.PAYER_COVERAGE = (BigDecimal) dis.readObject();

					this.REASONCODE = readString(dis);

					this.REASONDESCRIPTION = readString(dis);

					this.NET_REVENUE = (BigDecimal) dis.readObject();

					length = dis.readByte();
					if (length == -1) {
						this.VISIT_DURATION = null;
					} else {
						this.VISIT_DURATION = dis.readLong();
					}

					this.ENCOUNTER_YEAR = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Id, dos);

				// java.util.Date

				writeDate(this.START, dos);

				// java.util.Date

				writeDate(this.STOP, dos);

				// String

				writeString(this.PATIENT, dos);

				// String

				writeString(this.ORGANIZATION, dos);

				// String

				writeString(this.PROVIDER, dos);

				// String

				writeString(this.PAYER, dos);

				// String

				writeString(this.ENCOUNTERCLASS, dos);

				// String

				writeString(this.CODE, dos);

				// String

				writeString(this.DESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.BASE_ENCOUNTER_COST);

				// BigDecimal

				dos.writeObject(this.TOTAL_CLAIM_COST);

				// BigDecimal

				dos.writeObject(this.PAYER_COVERAGE);

				// String

				writeString(this.REASONCODE, dos);

				// String

				writeString(this.REASONDESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.NET_REVENUE);

				// Long

				if (this.VISIT_DURATION == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.VISIT_DURATION);
				}

				// Integer

				writeInteger(this.ENCOUNTER_YEAR, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Id, dos);

				// java.util.Date

				writeDate(this.START, dos);

				// java.util.Date

				writeDate(this.STOP, dos);

				// String

				writeString(this.PATIENT, dos);

				// String

				writeString(this.ORGANIZATION, dos);

				// String

				writeString(this.PROVIDER, dos);

				// String

				writeString(this.PAYER, dos);

				// String

				writeString(this.ENCOUNTERCLASS, dos);

				// String

				writeString(this.CODE, dos);

				// String

				writeString(this.DESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.BASE_ENCOUNTER_COST);

				// BigDecimal

				dos.writeObject(this.TOTAL_CLAIM_COST);

				// BigDecimal

				dos.writeObject(this.PAYER_COVERAGE);

				// String

				writeString(this.REASONCODE, dos);

				// String

				writeString(this.REASONDESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.NET_REVENUE);

				// Long

				if (this.VISIT_DURATION == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.VISIT_DURATION);
				}

				// Integer

				writeInteger(this.ENCOUNTER_YEAR, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("Id=" + Id);
			sb.append(",START=" + String.valueOf(START));
			sb.append(",STOP=" + String.valueOf(STOP));
			sb.append(",PATIENT=" + PATIENT);
			sb.append(",ORGANIZATION=" + ORGANIZATION);
			sb.append(",PROVIDER=" + PROVIDER);
			sb.append(",PAYER=" + PAYER);
			sb.append(",ENCOUNTERCLASS=" + ENCOUNTERCLASS);
			sb.append(",CODE=" + CODE);
			sb.append(",DESCRIPTION=" + DESCRIPTION);
			sb.append(",BASE_ENCOUNTER_COST=" + String.valueOf(BASE_ENCOUNTER_COST));
			sb.append(",TOTAL_CLAIM_COST=" + String.valueOf(TOTAL_CLAIM_COST));
			sb.append(",PAYER_COVERAGE=" + String.valueOf(PAYER_COVERAGE));
			sb.append(",REASONCODE=" + REASONCODE);
			sb.append(",REASONDESCRIPTION=" + REASONDESCRIPTION);
			sb.append(",NET_REVENUE=" + String.valueOf(NET_REVENUE));
			sb.append(",VISIT_DURATION=" + String.valueOf(VISIT_DURATION));
			sb.append(",ENCOUNTER_YEAR=" + String.valueOf(ENCOUNTER_YEAR));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_encountersStruct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Id, other.Id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row2Struct implements routines.system.IPersistableRow<row2Struct> {
		final static byte[] commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters = new byte[0];
		static byte[] commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[0];

		public String Id;

		public String getId() {
			return this.Id;
		}

		public java.util.Date START;

		public java.util.Date getSTART() {
			return this.START;
		}

		public java.util.Date STOP;

		public java.util.Date getSTOP() {
			return this.STOP;
		}

		public String PATIENT;

		public String getPATIENT() {
			return this.PATIENT;
		}

		public String ORGANIZATION;

		public String getORGANIZATION() {
			return this.ORGANIZATION;
		}

		public String PROVIDER;

		public String getPROVIDER() {
			return this.PROVIDER;
		}

		public String PAYER;

		public String getPAYER() {
			return this.PAYER;
		}

		public String ENCOUNTERCLASS;

		public String getENCOUNTERCLASS() {
			return this.ENCOUNTERCLASS;
		}

		public String CODE;

		public String getCODE() {
			return this.CODE;
		}

		public String DESCRIPTION;

		public String getDESCRIPTION() {
			return this.DESCRIPTION;
		}

		public BigDecimal BASE_ENCOUNTER_COST;

		public BigDecimal getBASE_ENCOUNTER_COST() {
			return this.BASE_ENCOUNTER_COST;
		}

		public BigDecimal TOTAL_CLAIM_COST;

		public BigDecimal getTOTAL_CLAIM_COST() {
			return this.TOTAL_CLAIM_COST;
		}

		public BigDecimal PAYER_COVERAGE;

		public BigDecimal getPAYER_COVERAGE() {
			return this.PAYER_COVERAGE;
		}

		public String REASONCODE;

		public String getREASONCODE() {
			return this.REASONCODE;
		}

		public String REASONDESCRIPTION;

		public String getREASONDESCRIPTION() {
			return this.REASONDESCRIPTION;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length) {
					if (length < 1024 && commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length == 0) {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[1024];
					} else {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length);
				strReturn = new String(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length) {
					if (length < 1024 && commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length == 0) {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[1024];
					} else {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length);
				strReturn = new String(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters) {

				try {

					int length = 0;

					this.Id = readString(dis);

					this.START = readDate(dis);

					this.STOP = readDate(dis);

					this.PATIENT = readString(dis);

					this.ORGANIZATION = readString(dis);

					this.PROVIDER = readString(dis);

					this.PAYER = readString(dis);

					this.ENCOUNTERCLASS = readString(dis);

					this.CODE = readString(dis);

					this.DESCRIPTION = readString(dis);

					this.BASE_ENCOUNTER_COST = (BigDecimal) dis.readObject();

					this.TOTAL_CLAIM_COST = (BigDecimal) dis.readObject();

					this.PAYER_COVERAGE = (BigDecimal) dis.readObject();

					this.REASONCODE = readString(dis);

					this.REASONDESCRIPTION = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters) {

				try {

					int length = 0;

					this.Id = readString(dis);

					this.START = readDate(dis);

					this.STOP = readDate(dis);

					this.PATIENT = readString(dis);

					this.ORGANIZATION = readString(dis);

					this.PROVIDER = readString(dis);

					this.PAYER = readString(dis);

					this.ENCOUNTERCLASS = readString(dis);

					this.CODE = readString(dis);

					this.DESCRIPTION = readString(dis);

					this.BASE_ENCOUNTER_COST = (BigDecimal) dis.readObject();

					this.TOTAL_CLAIM_COST = (BigDecimal) dis.readObject();

					this.PAYER_COVERAGE = (BigDecimal) dis.readObject();

					this.REASONCODE = readString(dis);

					this.REASONDESCRIPTION = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Id, dos);

				// java.util.Date

				writeDate(this.START, dos);

				// java.util.Date

				writeDate(this.STOP, dos);

				// String

				writeString(this.PATIENT, dos);

				// String

				writeString(this.ORGANIZATION, dos);

				// String

				writeString(this.PROVIDER, dos);

				// String

				writeString(this.PAYER, dos);

				// String

				writeString(this.ENCOUNTERCLASS, dos);

				// String

				writeString(this.CODE, dos);

				// String

				writeString(this.DESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.BASE_ENCOUNTER_COST);

				// BigDecimal

				dos.writeObject(this.TOTAL_CLAIM_COST);

				// BigDecimal

				dos.writeObject(this.PAYER_COVERAGE);

				// String

				writeString(this.REASONCODE, dos);

				// String

				writeString(this.REASONDESCRIPTION, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Id, dos);

				// java.util.Date

				writeDate(this.START, dos);

				// java.util.Date

				writeDate(this.STOP, dos);

				// String

				writeString(this.PATIENT, dos);

				// String

				writeString(this.ORGANIZATION, dos);

				// String

				writeString(this.PROVIDER, dos);

				// String

				writeString(this.PAYER, dos);

				// String

				writeString(this.ENCOUNTERCLASS, dos);

				// String

				writeString(this.CODE, dos);

				// String

				writeString(this.DESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.BASE_ENCOUNTER_COST);

				// BigDecimal

				dos.writeObject(this.TOTAL_CLAIM_COST);

				// BigDecimal

				dos.writeObject(this.PAYER_COVERAGE);

				// String

				writeString(this.REASONCODE, dos);

				// String

				writeString(this.REASONDESCRIPTION, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("Id=" + Id);
			sb.append(",START=" + String.valueOf(START));
			sb.append(",STOP=" + String.valueOf(STOP));
			sb.append(",PATIENT=" + PATIENT);
			sb.append(",ORGANIZATION=" + ORGANIZATION);
			sb.append(",PROVIDER=" + PROVIDER);
			sb.append(",PAYER=" + PAYER);
			sb.append(",ENCOUNTERCLASS=" + ENCOUNTERCLASS);
			sb.append(",CODE=" + CODE);
			sb.append(",DESCRIPTION=" + DESCRIPTION);
			sb.append(",BASE_ENCOUNTER_COST=" + String.valueOf(BASE_ENCOUNTER_COST));
			sb.append(",TOTAL_CLAIM_COST=" + String.valueOf(TOTAL_CLAIM_COST));
			sb.append(",PAYER_COVERAGE=" + String.valueOf(PAYER_COVERAGE));
			sb.append(",REASONCODE=" + REASONCODE);
			sb.append(",REASONDESCRIPTION=" + REASONDESCRIPTION);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row2Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row1Struct implements routines.system.IPersistableRow<row1Struct> {
		final static byte[] commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters = new byte[0];
		static byte[] commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String Id;

		public String getId() {
			return this.Id;
		}

		public java.util.Date START;

		public java.util.Date getSTART() {
			return this.START;
		}

		public java.util.Date STOP;

		public java.util.Date getSTOP() {
			return this.STOP;
		}

		public String PATIENT;

		public String getPATIENT() {
			return this.PATIENT;
		}

		public String ORGANIZATION;

		public String getORGANIZATION() {
			return this.ORGANIZATION;
		}

		public String PROVIDER;

		public String getPROVIDER() {
			return this.PROVIDER;
		}

		public String PAYER;

		public String getPAYER() {
			return this.PAYER;
		}

		public String ENCOUNTERCLASS;

		public String getENCOUNTERCLASS() {
			return this.ENCOUNTERCLASS;
		}

		public String CODE;

		public String getCODE() {
			return this.CODE;
		}

		public String DESCRIPTION;

		public String getDESCRIPTION() {
			return this.DESCRIPTION;
		}

		public BigDecimal BASE_ENCOUNTER_COST;

		public BigDecimal getBASE_ENCOUNTER_COST() {
			return this.BASE_ENCOUNTER_COST;
		}

		public BigDecimal TOTAL_CLAIM_COST;

		public BigDecimal getTOTAL_CLAIM_COST() {
			return this.TOTAL_CLAIM_COST;
		}

		public BigDecimal PAYER_COVERAGE;

		public BigDecimal getPAYER_COVERAGE() {
			return this.PAYER_COVERAGE;
		}

		public String REASONCODE;

		public String getREASONCODE() {
			return this.REASONCODE;
		}

		public String REASONDESCRIPTION;

		public String getREASONDESCRIPTION() {
			return this.REASONDESCRIPTION;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Id == null) ? 0 : this.Id.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row1Struct other = (row1Struct) obj;

			if (this.Id == null) {
				if (other.Id != null)
					return false;

			} else if (!this.Id.equals(other.Id))

				return false;

			return true;
		}

		public void copyDataTo(row1Struct other) {

			other.Id = this.Id;
			other.START = this.START;
			other.STOP = this.STOP;
			other.PATIENT = this.PATIENT;
			other.ORGANIZATION = this.ORGANIZATION;
			other.PROVIDER = this.PROVIDER;
			other.PAYER = this.PAYER;
			other.ENCOUNTERCLASS = this.ENCOUNTERCLASS;
			other.CODE = this.CODE;
			other.DESCRIPTION = this.DESCRIPTION;
			other.BASE_ENCOUNTER_COST = this.BASE_ENCOUNTER_COST;
			other.TOTAL_CLAIM_COST = this.TOTAL_CLAIM_COST;
			other.PAYER_COVERAGE = this.PAYER_COVERAGE;
			other.REASONCODE = this.REASONCODE;
			other.REASONDESCRIPTION = this.REASONDESCRIPTION;

		}

		public void copyKeysDataTo(row1Struct other) {

			other.Id = this.Id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length) {
					if (length < 1024 && commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length == 0) {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[1024];
					} else {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length);
				strReturn = new String(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length) {
					if (length < 1024 && commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters.length == 0) {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[1024];
					} else {
						commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length);
				strReturn = new String(commonByteArray_PROJET_MEDICAL_Job_ETL_Encounters, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters) {

				try {

					int length = 0;

					this.Id = readString(dis);

					this.START = readDate(dis);

					this.STOP = readDate(dis);

					this.PATIENT = readString(dis);

					this.ORGANIZATION = readString(dis);

					this.PROVIDER = readString(dis);

					this.PAYER = readString(dis);

					this.ENCOUNTERCLASS = readString(dis);

					this.CODE = readString(dis);

					this.DESCRIPTION = readString(dis);

					this.BASE_ENCOUNTER_COST = (BigDecimal) dis.readObject();

					this.TOTAL_CLAIM_COST = (BigDecimal) dis.readObject();

					this.PAYER_COVERAGE = (BigDecimal) dis.readObject();

					this.REASONCODE = readString(dis);

					this.REASONDESCRIPTION = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PROJET_MEDICAL_Job_ETL_Encounters) {

				try {

					int length = 0;

					this.Id = readString(dis);

					this.START = readDate(dis);

					this.STOP = readDate(dis);

					this.PATIENT = readString(dis);

					this.ORGANIZATION = readString(dis);

					this.PROVIDER = readString(dis);

					this.PAYER = readString(dis);

					this.ENCOUNTERCLASS = readString(dis);

					this.CODE = readString(dis);

					this.DESCRIPTION = readString(dis);

					this.BASE_ENCOUNTER_COST = (BigDecimal) dis.readObject();

					this.TOTAL_CLAIM_COST = (BigDecimal) dis.readObject();

					this.PAYER_COVERAGE = (BigDecimal) dis.readObject();

					this.REASONCODE = readString(dis);

					this.REASONDESCRIPTION = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Id, dos);

				// java.util.Date

				writeDate(this.START, dos);

				// java.util.Date

				writeDate(this.STOP, dos);

				// String

				writeString(this.PATIENT, dos);

				// String

				writeString(this.ORGANIZATION, dos);

				// String

				writeString(this.PROVIDER, dos);

				// String

				writeString(this.PAYER, dos);

				// String

				writeString(this.ENCOUNTERCLASS, dos);

				// String

				writeString(this.CODE, dos);

				// String

				writeString(this.DESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.BASE_ENCOUNTER_COST);

				// BigDecimal

				dos.writeObject(this.TOTAL_CLAIM_COST);

				// BigDecimal

				dos.writeObject(this.PAYER_COVERAGE);

				// String

				writeString(this.REASONCODE, dos);

				// String

				writeString(this.REASONDESCRIPTION, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Id, dos);

				// java.util.Date

				writeDate(this.START, dos);

				// java.util.Date

				writeDate(this.STOP, dos);

				// String

				writeString(this.PATIENT, dos);

				// String

				writeString(this.ORGANIZATION, dos);

				// String

				writeString(this.PROVIDER, dos);

				// String

				writeString(this.PAYER, dos);

				// String

				writeString(this.ENCOUNTERCLASS, dos);

				// String

				writeString(this.CODE, dos);

				// String

				writeString(this.DESCRIPTION, dos);

				// BigDecimal

				dos.writeObject(this.BASE_ENCOUNTER_COST);

				// BigDecimal

				dos.writeObject(this.TOTAL_CLAIM_COST);

				// BigDecimal

				dos.writeObject(this.PAYER_COVERAGE);

				// String

				writeString(this.REASONCODE, dos);

				// String

				writeString(this.REASONDESCRIPTION, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("Id=" + Id);
			sb.append(",START=" + String.valueOf(START));
			sb.append(",STOP=" + String.valueOf(STOP));
			sb.append(",PATIENT=" + PATIENT);
			sb.append(",ORGANIZATION=" + ORGANIZATION);
			sb.append(",PROVIDER=" + PROVIDER);
			sb.append(",PAYER=" + PAYER);
			sb.append(",ENCOUNTERCLASS=" + ENCOUNTERCLASS);
			sb.append(",CODE=" + CODE);
			sb.append(",DESCRIPTION=" + DESCRIPTION);
			sb.append(",BASE_ENCOUNTER_COST=" + String.valueOf(BASE_ENCOUNTER_COST));
			sb.append(",TOTAL_CLAIM_COST=" + String.valueOf(TOTAL_CLAIM_COST));
			sb.append(",PAYER_COVERAGE=" + String.valueOf(PAYER_COVERAGE));
			sb.append(",REASONCODE=" + REASONCODE);
			sb.append(",REASONDESCRIPTION=" + REASONDESCRIPTION);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row1Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Id, other.Id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tFileInputDelimited_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row1Struct row1 = new row1Struct();
				row2Struct row2 = new row2Struct();
				out_encountersStruct out_encounters = new out_encountersStruct();

				/**
				 * [tFileOutputDelimited_1 begin ] start
				 */

				ok_Hash.put("tFileOutputDelimited_1", false);
				start_Hash.put("tFileOutputDelimited_1", System.currentTimeMillis());

				currentComponent = "tFileOutputDelimited_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_encounters");
				}

				int tos_count_tFileOutputDelimited_1 = 0;

				String fileName_tFileOutputDelimited_1 = "";
				fileName_tFileOutputDelimited_1 = (new java.io.File(
						"C:/Talend/TOS_DI-20211109_1610-V8.0.1/TOS_DI-20211109_1610-V8.0.1/workspace/Output/Fact_Encounters.csv"))
								.getAbsolutePath().replace("\\", "/");
				String fullName_tFileOutputDelimited_1 = null;
				String extension_tFileOutputDelimited_1 = null;
				String directory_tFileOutputDelimited_1 = null;
				if ((fileName_tFileOutputDelimited_1.indexOf("/") != -1)) {
					if (fileName_tFileOutputDelimited_1.lastIndexOf(".") < fileName_tFileOutputDelimited_1
							.lastIndexOf("/")) {
						fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1;
						extension_tFileOutputDelimited_1 = "";
					} else {
						fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1.substring(0,
								fileName_tFileOutputDelimited_1.lastIndexOf("."));
						extension_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1
								.substring(fileName_tFileOutputDelimited_1.lastIndexOf("."));
					}
					directory_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1.substring(0,
							fileName_tFileOutputDelimited_1.lastIndexOf("/"));
				} else {
					if (fileName_tFileOutputDelimited_1.lastIndexOf(".") != -1) {
						fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1.substring(0,
								fileName_tFileOutputDelimited_1.lastIndexOf("."));
						extension_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1
								.substring(fileName_tFileOutputDelimited_1.lastIndexOf("."));
					} else {
						fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1;
						extension_tFileOutputDelimited_1 = "";
					}
					directory_tFileOutputDelimited_1 = "";
				}
				boolean isFileGenerated_tFileOutputDelimited_1 = true;
				java.io.File filetFileOutputDelimited_1 = new java.io.File(fileName_tFileOutputDelimited_1);
				globalMap.put("tFileOutputDelimited_1_FILE_NAME", fileName_tFileOutputDelimited_1);
				String[] headColutFileOutputDelimited_1 = new String[18];
				class CSVBasicSet_tFileOutputDelimited_1 {
					private char field_Delim;
					private char row_Delim;
					private char escape;
					private char textEnclosure;
					private boolean useCRLFRecordDelimiter;

					public boolean isUseCRLFRecordDelimiter() {
						return useCRLFRecordDelimiter;
					}

					public void setFieldSeparator(String fieldSep) throws IllegalArgumentException {
						char field_Delim_tFileOutputDelimited_1[] = null;

						// support passing value (property: Field Separator) by 'context.fs' or
						// 'globalMap.get("fs")'.
						if (fieldSep.length() > 0) {
							field_Delim_tFileOutputDelimited_1 = fieldSep.toCharArray();
						} else {
							throw new IllegalArgumentException("Field Separator must be assigned a char.");
						}
						this.field_Delim = field_Delim_tFileOutputDelimited_1[0];
					}

					public char getFieldDelim() {
						if (this.field_Delim == 0) {
							setFieldSeparator(",");
						}
						return this.field_Delim;
					}

					public void setRowSeparator(String rowSep) {
						if ("\r\n".equals(rowSep)) {
							useCRLFRecordDelimiter = true;
							return;
						}
						char row_DelimtFileOutputDelimited_1[] = null;

						// support passing value (property: Row Separator) by 'context.rs' or
						// 'globalMap.get("rs")'.
						if (rowSep.length() > 0) {
							row_DelimtFileOutputDelimited_1 = rowSep.toCharArray();
						} else {
							throw new IllegalArgumentException("Row Separator must be assigned a char.");
						}
						this.row_Delim = row_DelimtFileOutputDelimited_1[0];
					}

					public char getRowDelim() {
						if (this.row_Delim == 0) {
							setRowSeparator("\n");
						}
						return this.row_Delim;
					}

					public void setEscapeAndTextEnclosure(String strEscape, String strTextEnclosure)
							throws IllegalArgumentException {
						if (strEscape.length() <= 0) {
							throw new IllegalArgumentException("Escape Char must be assigned a char.");
						}

						if ("".equals(strTextEnclosure))
							strTextEnclosure = "\0";
						char textEnclosure_tFileOutputDelimited_1[] = null;

						if (strTextEnclosure.length() > 0) {
							textEnclosure_tFileOutputDelimited_1 = strTextEnclosure.toCharArray();
						} else {
							throw new IllegalArgumentException("Text Enclosure must be assigned a char.");
						}

						this.textEnclosure = textEnclosure_tFileOutputDelimited_1[0];

						if (("\\").equals(strEscape)) {
							this.escape = '\\';
						} else if (strEscape.equals(strTextEnclosure)) {
							this.escape = this.textEnclosure;
						} else {
							// the default escape mode is double escape
							this.escape = this.textEnclosure;
						}

					}

					public char getEscapeChar() {
						return (char) this.escape;
					}

					public char getTextEnclosure() {
						return this.textEnclosure;
					}
				}

				int nb_line_tFileOutputDelimited_1 = 0;
				int splitedFileNo_tFileOutputDelimited_1 = 0;
				int currentRow_tFileOutputDelimited_1 = 0;

				CSVBasicSet_tFileOutputDelimited_1 csvSettings_tFileOutputDelimited_1 = new CSVBasicSet_tFileOutputDelimited_1();
				csvSettings_tFileOutputDelimited_1.setFieldSeparator(",");
				csvSettings_tFileOutputDelimited_1.setRowSeparator("\n");
				csvSettings_tFileOutputDelimited_1.setEscapeAndTextEnclosure("\"", "\"");
				// create directory only if not exists
				if (directory_tFileOutputDelimited_1 != null && directory_tFileOutputDelimited_1.trim().length() != 0) {
					java.io.File dir_tFileOutputDelimited_1 = new java.io.File(directory_tFileOutputDelimited_1);
					if (!dir_tFileOutputDelimited_1.exists()) {
						dir_tFileOutputDelimited_1.mkdirs();
					}
				}
				com.talend.csv.CSVWriter CsvWritertFileOutputDelimited_1 = null;

				java.io.File fileToDelete_tFileOutputDelimited_1 = new java.io.File(fileName_tFileOutputDelimited_1);
				if (fileToDelete_tFileOutputDelimited_1.exists()) {
					fileToDelete_tFileOutputDelimited_1.delete();
				}
				CsvWritertFileOutputDelimited_1 = new com.talend.csv.CSVWriter(
						new java.io.BufferedWriter(new java.io.OutputStreamWriter(
								new java.io.FileOutputStream(fileName_tFileOutputDelimited_1, false), "ISO-8859-15")));
				CsvWritertFileOutputDelimited_1.setSeparator(csvSettings_tFileOutputDelimited_1.getFieldDelim());
				if (!csvSettings_tFileOutputDelimited_1.isUseCRLFRecordDelimiter()
						&& csvSettings_tFileOutputDelimited_1.getRowDelim() != '\r'
						&& csvSettings_tFileOutputDelimited_1.getRowDelim() != '\n') {
					CsvWritertFileOutputDelimited_1.setLineEnd("" + csvSettings_tFileOutputDelimited_1.getRowDelim());
				}
				if (filetFileOutputDelimited_1.length() == 0) {
					headColutFileOutputDelimited_1[0] = "Id";
					headColutFileOutputDelimited_1[1] = "START";
					headColutFileOutputDelimited_1[2] = "STOP";
					headColutFileOutputDelimited_1[3] = "PATIENT";
					headColutFileOutputDelimited_1[4] = "ORGANIZATION";
					headColutFileOutputDelimited_1[5] = "PROVIDER";
					headColutFileOutputDelimited_1[6] = "PAYER";
					headColutFileOutputDelimited_1[7] = "ENCOUNTERCLASS";
					headColutFileOutputDelimited_1[8] = "CODE";
					headColutFileOutputDelimited_1[9] = "DESCRIPTION";
					headColutFileOutputDelimited_1[10] = "BASE_ENCOUNTER_COST";
					headColutFileOutputDelimited_1[11] = "TOTAL_CLAIM_COST";
					headColutFileOutputDelimited_1[12] = "PAYER_COVERAGE";
					headColutFileOutputDelimited_1[13] = "REASONCODE";
					headColutFileOutputDelimited_1[14] = "REASONDESCRIPTION";
					headColutFileOutputDelimited_1[15] = "NET_REVENUE";
					headColutFileOutputDelimited_1[16] = "VISIT_DURATION";
					headColutFileOutputDelimited_1[17] = "ENCOUNTER_YEAR";
					CsvWritertFileOutputDelimited_1.writeNext(headColutFileOutputDelimited_1);
					CsvWritertFileOutputDelimited_1.flush();
				}
				CsvWritertFileOutputDelimited_1.setEscapeChar(csvSettings_tFileOutputDelimited_1.getEscapeChar());
				CsvWritertFileOutputDelimited_1.setQuoteChar(csvSettings_tFileOutputDelimited_1.getTextEnclosure());
				CsvWritertFileOutputDelimited_1.setQuoteStatus(com.talend.csv.CSVWriter.QuoteStatus.FORCE);

				resourceMap.put("CsvWriter_tFileOutputDelimited_1", CsvWritertFileOutputDelimited_1);
				resourceMap.put("nb_line_tFileOutputDelimited_1", nb_line_tFileOutputDelimited_1);

				/**
				 * [tFileOutputDelimited_1 begin ] stop
				 */

				/**
				 * [tMap_1 begin ] start
				 */

				ok_Hash.put("tMap_1", false);
				start_Hash.put("tMap_1", System.currentTimeMillis());

				currentComponent = "tMap_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row2");
				}

				int tos_count_tMap_1 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_1__Struct {
				}
				Var__tMap_1__Struct Var__tMap_1 = new Var__tMap_1__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_encountersStruct out_encounters_tmp = new out_encountersStruct();
// ###############################

				/**
				 * [tMap_1 begin ] stop
				 */

				/**
				 * [tUniqRow_1 begin ] start
				 */

				ok_Hash.put("tUniqRow_1", false);
				start_Hash.put("tUniqRow_1", System.currentTimeMillis());

				currentComponent = "tUniqRow_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row1");
				}

				int tos_count_tUniqRow_1 = 0;

				class KeyStruct_tUniqRow_1 {

					private static final int DEFAULT_HASHCODE = 1;
					private static final int PRIME = 31;
					private int hashCode = DEFAULT_HASHCODE;
					public boolean hashCodeDirty = true;

					String Id;

					@Override
					public int hashCode() {
						if (this.hashCodeDirty) {
							final int prime = PRIME;
							int result = DEFAULT_HASHCODE;

							result = prime * result + ((this.Id == null) ? 0 : this.Id.hashCode());

							this.hashCode = result;
							this.hashCodeDirty = false;
						}
						return this.hashCode;
					}

					@Override
					public boolean equals(Object obj) {
						if (this == obj)
							return true;
						if (obj == null)
							return false;
						if (getClass() != obj.getClass())
							return false;
						final KeyStruct_tUniqRow_1 other = (KeyStruct_tUniqRow_1) obj;

						if (this.Id == null) {
							if (other.Id != null)
								return false;

						} else if (!this.Id.equals(other.Id))

							return false;

						return true;
					}

				}

				int nb_uniques_tUniqRow_1 = 0;
				int nb_duplicates_tUniqRow_1 = 0;
				KeyStruct_tUniqRow_1 finder_tUniqRow_1 = new KeyStruct_tUniqRow_1();
				java.util.Set<KeyStruct_tUniqRow_1> keystUniqRow_1 = new java.util.HashSet<KeyStruct_tUniqRow_1>();

				/**
				 * [tUniqRow_1 begin ] stop
				 */

				/**
				 * [tFileInputDelimited_1 begin ] start
				 */

				ok_Hash.put("tFileInputDelimited_1", false);
				start_Hash.put("tFileInputDelimited_1", System.currentTimeMillis());

				currentComponent = "tFileInputDelimited_1";

				int tos_count_tFileInputDelimited_1 = 0;

				final routines.system.RowState rowstate_tFileInputDelimited_1 = new routines.system.RowState();

				int nb_line_tFileInputDelimited_1 = 0;
				org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_1 = null;
				int limit_tFileInputDelimited_1 = -1;
				try {

					Object filename_tFileInputDelimited_1 = "C:/Users/houda/Desktop/IIR/5IIR/PFA/DATASETS/synthea-patient-pop2-csv/encounters.csv";
					if (filename_tFileInputDelimited_1 instanceof java.io.InputStream) {

						int footer_value_tFileInputDelimited_1 = 0, random_value_tFileInputDelimited_1 = -1;
						if (footer_value_tFileInputDelimited_1 > 0 || random_value_tFileInputDelimited_1 > 0) {
							throw new java.lang.Exception(
									"When the input source is a stream,footer and random shouldn't be bigger than 0.");
						}

					}
					try {
						fid_tFileInputDelimited_1 = new org.talend.fileprocess.FileInputDelimited(
								"C:/Users/houda/Desktop/IIR/5IIR/PFA/DATASETS/synthea-patient-pop2-csv/encounters.csv",
								"UTF-8", ",", "\n", false, 1, 0, limit_tFileInputDelimited_1, -1, false);
					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					}

					while (fid_tFileInputDelimited_1 != null && fid_tFileInputDelimited_1.nextRecord()) {
						rowstate_tFileInputDelimited_1.reset();

						row1 = null;

						boolean whetherReject_tFileInputDelimited_1 = false;
						row1 = new row1Struct();
						try {

							int columnIndexWithD_tFileInputDelimited_1 = 0;

							String temp = "";

							columnIndexWithD_tFileInputDelimited_1 = 0;

							row1.Id = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 1;

							temp = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);
							if (temp.length() > 0) {

								try {

									row1.START = ParserUtils.parseTo_Date(temp, "yyyy-MM-dd'T'HH:mm:ss'Z'");

								} catch (java.lang.Exception ex_tFileInputDelimited_1) {
									globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE",
											ex_tFileInputDelimited_1.getMessage());
									rowstate_tFileInputDelimited_1.setException(new RuntimeException(String.format(
											"Couldn't parse value for column '%s' in '%s', value is '%s'. Details: %s",
											"START", "row1", temp, ex_tFileInputDelimited_1),
											ex_tFileInputDelimited_1));
								}

							} else {

								row1.START = null;

							}

							columnIndexWithD_tFileInputDelimited_1 = 2;

							temp = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);
							if (temp.length() > 0) {

								try {

									row1.STOP = ParserUtils.parseTo_Date(temp, "yyyy-MM-dd'T'HH:mm:ss'Z'");

								} catch (java.lang.Exception ex_tFileInputDelimited_1) {
									globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE",
											ex_tFileInputDelimited_1.getMessage());
									rowstate_tFileInputDelimited_1.setException(new RuntimeException(String.format(
											"Couldn't parse value for column '%s' in '%s', value is '%s'. Details: %s",
											"STOP", "row1", temp, ex_tFileInputDelimited_1), ex_tFileInputDelimited_1));
								}

							} else {

								row1.STOP = null;

							}

							columnIndexWithD_tFileInputDelimited_1 = 3;

							row1.PATIENT = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 4;

							row1.ORGANIZATION = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 5;

							row1.PROVIDER = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 6;

							row1.PAYER = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 7;

							row1.ENCOUNTERCLASS = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 8;

							row1.CODE = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 9;

							row1.DESCRIPTION = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 10;

							temp = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);
							if (temp.length() > 0) {

								try {

									row1.BASE_ENCOUNTER_COST = ParserUtils.parseTo_BigDecimal(temp);

								} catch (java.lang.Exception ex_tFileInputDelimited_1) {
									globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE",
											ex_tFileInputDelimited_1.getMessage());
									rowstate_tFileInputDelimited_1.setException(new RuntimeException(String.format(
											"Couldn't parse value for column '%s' in '%s', value is '%s'. Details: %s",
											"BASE_ENCOUNTER_COST", "row1", temp, ex_tFileInputDelimited_1),
											ex_tFileInputDelimited_1));
								}

							} else {

								row1.BASE_ENCOUNTER_COST = null;

							}

							columnIndexWithD_tFileInputDelimited_1 = 11;

							temp = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);
							if (temp.length() > 0) {

								try {

									row1.TOTAL_CLAIM_COST = ParserUtils.parseTo_BigDecimal(temp);

								} catch (java.lang.Exception ex_tFileInputDelimited_1) {
									globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE",
											ex_tFileInputDelimited_1.getMessage());
									rowstate_tFileInputDelimited_1.setException(new RuntimeException(String.format(
											"Couldn't parse value for column '%s' in '%s', value is '%s'. Details: %s",
											"TOTAL_CLAIM_COST", "row1", temp, ex_tFileInputDelimited_1),
											ex_tFileInputDelimited_1));
								}

							} else {

								row1.TOTAL_CLAIM_COST = null;

							}

							columnIndexWithD_tFileInputDelimited_1 = 12;

							temp = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);
							if (temp.length() > 0) {

								try {

									row1.PAYER_COVERAGE = ParserUtils.parseTo_BigDecimal(temp);

								} catch (java.lang.Exception ex_tFileInputDelimited_1) {
									globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE",
											ex_tFileInputDelimited_1.getMessage());
									rowstate_tFileInputDelimited_1.setException(new RuntimeException(String.format(
											"Couldn't parse value for column '%s' in '%s', value is '%s'. Details: %s",
											"PAYER_COVERAGE", "row1", temp, ex_tFileInputDelimited_1),
											ex_tFileInputDelimited_1));
								}

							} else {

								row1.PAYER_COVERAGE = null;

							}

							columnIndexWithD_tFileInputDelimited_1 = 13;

							row1.REASONCODE = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 14;

							row1.REASONDESCRIPTION = fid_tFileInputDelimited_1
									.get(columnIndexWithD_tFileInputDelimited_1);

							if (rowstate_tFileInputDelimited_1.getException() != null) {
								throw rowstate_tFileInputDelimited_1.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_1 = true;

							System.err.println(e.getMessage());
							row1 = null;

						}

						/**
						 * [tFileInputDelimited_1 begin ] stop
						 */

						/**
						 * [tFileInputDelimited_1 main ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						tos_count_tFileInputDelimited_1++;

						/**
						 * [tFileInputDelimited_1 main ] stop
						 */

						/**
						 * [tFileInputDelimited_1 process_data_begin ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						/**
						 * [tFileInputDelimited_1 process_data_begin ] stop
						 */
// Start of branch "row1"
						if (row1 != null) {

							/**
							 * [tUniqRow_1 main ] start
							 */

							currentComponent = "tUniqRow_1";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row1"

								);
							}

							row2 = null;
							finder_tUniqRow_1.Id = row1.Id;
							finder_tUniqRow_1.hashCodeDirty = true;
							if (!keystUniqRow_1.contains(finder_tUniqRow_1)) {
								KeyStruct_tUniqRow_1 new_tUniqRow_1 = new KeyStruct_tUniqRow_1();

								new_tUniqRow_1.Id = row1.Id;

								keystUniqRow_1.add(new_tUniqRow_1);
								if (row2 == null) {

									row2 = new row2Struct();
								}
								row2.Id = row1.Id;
								row2.START = row1.START;
								row2.STOP = row1.STOP;
								row2.PATIENT = row1.PATIENT;
								row2.ORGANIZATION = row1.ORGANIZATION;
								row2.PROVIDER = row1.PROVIDER;
								row2.PAYER = row1.PAYER;
								row2.ENCOUNTERCLASS = row1.ENCOUNTERCLASS;
								row2.CODE = row1.CODE;
								row2.DESCRIPTION = row1.DESCRIPTION;
								row2.BASE_ENCOUNTER_COST = row1.BASE_ENCOUNTER_COST;
								row2.TOTAL_CLAIM_COST = row1.TOTAL_CLAIM_COST;
								row2.PAYER_COVERAGE = row1.PAYER_COVERAGE;
								row2.REASONCODE = row1.REASONCODE;
								row2.REASONDESCRIPTION = row1.REASONDESCRIPTION;
								nb_uniques_tUniqRow_1++;
							} else {
								nb_duplicates_tUniqRow_1++;
							}

							tos_count_tUniqRow_1++;

							/**
							 * [tUniqRow_1 main ] stop
							 */

							/**
							 * [tUniqRow_1 process_data_begin ] start
							 */

							currentComponent = "tUniqRow_1";

							/**
							 * [tUniqRow_1 process_data_begin ] stop
							 */
// Start of branch "row2"
							if (row2 != null) {

								/**
								 * [tMap_1 main ] start
								 */

								currentComponent = "tMap_1";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "row2"

									);
								}

								boolean hasCasePrimitiveKeyWithNull_tMap_1 = false;

								// ###############################
								// # Input tables (lookups)
								boolean rejectedInnerJoin_tMap_1 = false;
								boolean mainRowRejected_tMap_1 = false;

								// ###############################
								{ // start of Var scope

									// ###############################
									// # Vars tables

									Var__tMap_1__Struct Var = Var__tMap_1;// ###############################
									// ###############################
									// # Output tables

									out_encounters = null;

// # Output table : 'out_encounters'
									out_encounters_tmp.Id = row2.Id;
									out_encounters_tmp.START = row2.START;
									out_encounters_tmp.STOP = row2.STOP;
									out_encounters_tmp.PATIENT = row2.PATIENT;
									out_encounters_tmp.ORGANIZATION = row2.ORGANIZATION;
									out_encounters_tmp.PROVIDER = row2.PROVIDER;
									out_encounters_tmp.PAYER = row2.PAYER;
									out_encounters_tmp.ENCOUNTERCLASS = row2.ENCOUNTERCLASS;
									out_encounters_tmp.CODE = row2.CODE;
									out_encounters_tmp.DESCRIPTION = row2.DESCRIPTION;
									out_encounters_tmp.BASE_ENCOUNTER_COST = row2.BASE_ENCOUNTER_COST;
									out_encounters_tmp.TOTAL_CLAIM_COST = row2.TOTAL_CLAIM_COST;
									out_encounters_tmp.PAYER_COVERAGE = row2.PAYER_COVERAGE;
									out_encounters_tmp.REASONCODE = row2.REASONCODE;
									out_encounters_tmp.REASONDESCRIPTION = row2.REASONDESCRIPTION;
									out_encounters_tmp.NET_REVENUE = row2.TOTAL_CLAIM_COST
											.subtract(row2.PAYER_COVERAGE);
									out_encounters_tmp.VISIT_DURATION = TalendDate.diffDate(row2.STOP, row2.START,
											"mm");
									out_encounters_tmp.ENCOUNTER_YEAR = TalendDate.getPartOfDate("YEAR", row2.START);
									out_encounters = out_encounters_tmp;
// ###############################

								} // end of Var scope

								rejectedInnerJoin_tMap_1 = false;

								tos_count_tMap_1++;

								/**
								 * [tMap_1 main ] stop
								 */

								/**
								 * [tMap_1 process_data_begin ] start
								 */

								currentComponent = "tMap_1";

								/**
								 * [tMap_1 process_data_begin ] stop
								 */
// Start of branch "out_encounters"
								if (out_encounters != null) {

									/**
									 * [tFileOutputDelimited_1 main ] start
									 */

									currentComponent = "tFileOutputDelimited_1";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "out_encounters"

										);
									}

									String[] rowtFileOutputDelimited_1 = new String[18];
									rowtFileOutputDelimited_1[0] = out_encounters.Id == null ? null : out_encounters.Id;
									rowtFileOutputDelimited_1[1] = out_encounters.START == null ? null
											: FormatterUtils.format_Date(out_encounters.START,
													"yyyy-MM-dd'T'HH:mm:ss'Z'");
									rowtFileOutputDelimited_1[2] = out_encounters.STOP == null ? null
											: FormatterUtils.format_Date(out_encounters.STOP,
													"yyyy-MM-dd'T'HH:mm:ss'Z'");
									rowtFileOutputDelimited_1[3] = out_encounters.PATIENT == null ? null
											: out_encounters.PATIENT;
									rowtFileOutputDelimited_1[4] = out_encounters.ORGANIZATION == null ? null
											: out_encounters.ORGANIZATION;
									rowtFileOutputDelimited_1[5] = out_encounters.PROVIDER == null ? null
											: out_encounters.PROVIDER;
									rowtFileOutputDelimited_1[6] = out_encounters.PAYER == null ? null
											: out_encounters.PAYER;
									rowtFileOutputDelimited_1[7] = out_encounters.ENCOUNTERCLASS == null ? null
											: out_encounters.ENCOUNTERCLASS;
									rowtFileOutputDelimited_1[8] = out_encounters.CODE == null ? null
											: out_encounters.CODE;
									rowtFileOutputDelimited_1[9] = out_encounters.DESCRIPTION == null ? null
											: out_encounters.DESCRIPTION;
									rowtFileOutputDelimited_1[10] = out_encounters.BASE_ENCOUNTER_COST == null ? null
											: out_encounters.BASE_ENCOUNTER_COST
													.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString();
									rowtFileOutputDelimited_1[11] = out_encounters.TOTAL_CLAIM_COST == null ? null
											: out_encounters.TOTAL_CLAIM_COST
													.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString();
									rowtFileOutputDelimited_1[12] = out_encounters.PAYER_COVERAGE == null ? null
											: out_encounters.PAYER_COVERAGE.setScale(2, java.math.RoundingMode.HALF_UP)
													.toPlainString();
									rowtFileOutputDelimited_1[13] = out_encounters.REASONCODE == null ? null
											: out_encounters.REASONCODE;
									rowtFileOutputDelimited_1[14] = out_encounters.REASONDESCRIPTION == null ? null
											: out_encounters.REASONDESCRIPTION;
									rowtFileOutputDelimited_1[15] = out_encounters.NET_REVENUE == null ? null
											: out_encounters.NET_REVENUE.setScale(2, java.math.RoundingMode.HALF_UP)
													.toPlainString();
									rowtFileOutputDelimited_1[16] = out_encounters.VISIT_DURATION == null ? null
											: String.valueOf(out_encounters.VISIT_DURATION);
									rowtFileOutputDelimited_1[17] = out_encounters.ENCOUNTER_YEAR == null ? null
											: String.valueOf(out_encounters.ENCOUNTER_YEAR);
									nb_line_tFileOutputDelimited_1++;
									resourceMap.put("nb_line_tFileOutputDelimited_1", nb_line_tFileOutputDelimited_1);
									CsvWritertFileOutputDelimited_1.writeNext(rowtFileOutputDelimited_1);

									tos_count_tFileOutputDelimited_1++;

									/**
									 * [tFileOutputDelimited_1 main ] stop
									 */

									/**
									 * [tFileOutputDelimited_1 process_data_begin ] start
									 */

									currentComponent = "tFileOutputDelimited_1";

									/**
									 * [tFileOutputDelimited_1 process_data_begin ] stop
									 */

									/**
									 * [tFileOutputDelimited_1 process_data_end ] start
									 */

									currentComponent = "tFileOutputDelimited_1";

									/**
									 * [tFileOutputDelimited_1 process_data_end ] stop
									 */

								} // End of branch "out_encounters"

								/**
								 * [tMap_1 process_data_end ] start
								 */

								currentComponent = "tMap_1";

								/**
								 * [tMap_1 process_data_end ] stop
								 */

							} // End of branch "row2"

							/**
							 * [tUniqRow_1 process_data_end ] start
							 */

							currentComponent = "tUniqRow_1";

							/**
							 * [tUniqRow_1 process_data_end ] stop
							 */

						} // End of branch "row1"

						/**
						 * [tFileInputDelimited_1 process_data_end ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						/**
						 * [tFileInputDelimited_1 process_data_end ] stop
						 */

						/**
						 * [tFileInputDelimited_1 end ] start
						 */

						currentComponent = "tFileInputDelimited_1";

					}
				} finally {
					if (!((Object) ("C:/Users/houda/Desktop/IIR/5IIR/PFA/DATASETS/synthea-patient-pop2-csv/encounters.csv") instanceof java.io.InputStream)) {
						if (fid_tFileInputDelimited_1 != null) {
							fid_tFileInputDelimited_1.close();
						}
					}
					if (fid_tFileInputDelimited_1 != null) {
						globalMap.put("tFileInputDelimited_1_NB_LINE", fid_tFileInputDelimited_1.getRowNumber());

					}
				}

				ok_Hash.put("tFileInputDelimited_1", true);
				end_Hash.put("tFileInputDelimited_1", System.currentTimeMillis());

				/**
				 * [tFileInputDelimited_1 end ] stop
				 */

				/**
				 * [tUniqRow_1 end ] start
				 */

				currentComponent = "tUniqRow_1";

				globalMap.put("tUniqRow_1_NB_UNIQUES", nb_uniques_tUniqRow_1);
				globalMap.put("tUniqRow_1_NB_DUPLICATES", nb_duplicates_tUniqRow_1);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row1");
				}

				ok_Hash.put("tUniqRow_1", true);
				end_Hash.put("tUniqRow_1", System.currentTimeMillis());

				/**
				 * [tUniqRow_1 end ] stop
				 */

				/**
				 * [tMap_1 end ] start
				 */

				currentComponent = "tMap_1";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row2");
				}

				ok_Hash.put("tMap_1", true);
				end_Hash.put("tMap_1", System.currentTimeMillis());

				/**
				 * [tMap_1 end ] stop
				 */

				/**
				 * [tFileOutputDelimited_1 end ] start
				 */

				currentComponent = "tFileOutputDelimited_1";

				if (CsvWritertFileOutputDelimited_1 != null) {
					CsvWritertFileOutputDelimited_1.close();
				}

				globalMap.put("tFileOutputDelimited_1_NB_LINE", nb_line_tFileOutputDelimited_1);

				resourceMap.put("finish_tFileOutputDelimited_1", true);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_encounters");
				}

				ok_Hash.put("tFileOutputDelimited_1", true);
				end_Hash.put("tFileOutputDelimited_1", System.currentTimeMillis());

				/**
				 * [tFileOutputDelimited_1 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tFileInputDelimited_1 finally ] start
				 */

				currentComponent = "tFileInputDelimited_1";

				/**
				 * [tFileInputDelimited_1 finally ] stop
				 */

				/**
				 * [tUniqRow_1 finally ] start
				 */

				currentComponent = "tUniqRow_1";

				/**
				 * [tUniqRow_1 finally ] stop
				 */

				/**
				 * [tMap_1 finally ] start
				 */

				currentComponent = "tMap_1";

				/**
				 * [tMap_1 finally ] stop
				 */

				/**
				 * [tFileOutputDelimited_1 finally ] start
				 */

				currentComponent = "tFileOutputDelimited_1";

				if (resourceMap.get("finish_tFileOutputDelimited_1") == null) {

					com.talend.csv.CSVWriter CsvWritertFileOutputDelimited_1 = (com.talend.csv.CSVWriter) resourceMap
							.get("CsvWriter_tFileOutputDelimited_1");

					if (CsvWritertFileOutputDelimited_1 != null) {
						CsvWritertFileOutputDelimited_1.close();
					}

				}

				/**
				 * [tFileOutputDelimited_1 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", 1);
	}

	public String resuming_logs_dir_path = null;
	public String resuming_checkpoint_path = null;
	public String parent_part_launcher = null;
	private String resumeEntryMethodName = null;
	private boolean globalResumeTicket = false;

	public boolean watch = false;
	// portStats is null, it means don't execute the statistics
	public Integer portStats = null;
	public int portTraces = 4334;
	public String clientHost;
	public String defaultClientHost = "localhost";
	public String contextStr = "Default";
	public boolean isDefaultContext = true;
	public String pid = "0";
	public String rootPid = null;
	public String fatherPid = null;
	public String fatherNode = null;
	public long startTime = 0;
	public boolean isChildJob = false;
	public String log4jLevel = "";

	private boolean enableLogStash;

	private boolean execStat = true;

	private ThreadLocal<java.util.Map<String, String>> threadLocal = new ThreadLocal<java.util.Map<String, String>>() {
		protected java.util.Map<String, String> initialValue() {
			java.util.Map<String, String> threadRunResultMap = new java.util.HashMap<String, String>();
			threadRunResultMap.put("errorCode", null);
			threadRunResultMap.put("status", "");
			return threadRunResultMap;
		};
	};

	protected PropertiesWithType context_param = new PropertiesWithType();
	public java.util.Map<String, Object> parentContextMap = new java.util.HashMap<String, Object>();

	public String status = "";

	public static void main(String[] args) {
		final Job_ETL_Encounters Job_ETL_EncountersClass = new Job_ETL_Encounters();

		int exitCode = Job_ETL_EncountersClass.runJobInTOS(args);

		System.exit(exitCode);
	}

	public String[][] runJob(String[] args) {

		int exitCode = runJobInTOS(args);
		String[][] bufferValue = new String[][] { { Integer.toString(exitCode) } };

		return bufferValue;
	}

	public boolean hastBufferOutputComponent() {
		boolean hastBufferOutput = false;

		return hastBufferOutput;
	}

	public int runJobInTOS(String[] args) {
		// reset status
		status = "";

		String lastStr = "";
		for (String arg : args) {
			if (arg.equalsIgnoreCase("--context_param")) {
				lastStr = arg;
			} else if (lastStr.equals("")) {
				evalParam(arg);
			} else {
				evalParam(lastStr + " " + arg);
				lastStr = "";
			}
		}
		enableLogStash = "true".equalsIgnoreCase(System.getProperty("audit.enabled"));

		if (clientHost == null) {
			clientHost = defaultClientHost;
		}

		if (pid == null || "0".equals(pid)) {
			pid = TalendString.getAsciiRandomString(6);
		}

		if (rootPid == null) {
			rootPid = pid;
		}
		if (fatherPid == null) {
			fatherPid = pid;
		} else {
			isChildJob = true;
		}

		if (portStats != null) {
			// portStats = -1; //for testing
			if (portStats < 0 || portStats > 65535) {
				// issue:10869, the portStats is invalid, so this client socket can't open
				System.err.println("The statistics socket port " + portStats + " is invalid.");
				execStat = false;
			}
		} else {
			execStat = false;
		}
		boolean inOSGi = routines.system.BundleUtils.inOSGi();

		if (inOSGi) {
			java.util.Dictionary<String, Object> jobProperties = routines.system.BundleUtils.getJobProperties(jobName);

			if (jobProperties != null && jobProperties.get("context") != null) {
				contextStr = (String) jobProperties.get("context");
			}
		}

		try {
			// call job/subjob with an existing context, like: --context=production. if
			// without this parameter, there will use the default context instead.
			java.io.InputStream inContext = Job_ETL_Encounters.class.getClassLoader().getResourceAsStream(
					"projet_medical/job_etl_encounters_0_1/contexts/" + contextStr + ".properties");
			if (inContext == null) {
				inContext = Job_ETL_Encounters.class.getClassLoader()
						.getResourceAsStream("config/contexts/" + contextStr + ".properties");
			}
			if (inContext != null) {
				try {
					// defaultProps is in order to keep the original context value
					if (context != null && context.isEmpty()) {
						defaultProps.load(inContext);
						context = new ContextProperties(defaultProps);
					}
				} finally {
					inContext.close();
				}
			} else if (!isDefaultContext) {
				// print info and job continue to run, for case: context_param is not empty.
				System.err.println("Could not find the context " + contextStr);
			}

			if (!context_param.isEmpty()) {
				context.putAll(context_param);
				// set types for params from parentJobs
				for (Object key : context_param.keySet()) {
					String context_key = key.toString();
					String context_type = context_param.getContextType(context_key);
					context.setContextType(context_key, context_type);

				}
			}
			class ContextProcessing {
				private void processContext_0() {
				}

				public void processAllContext() {
					processContext_0();
				}
			}

			new ContextProcessing().processAllContext();
		} catch (java.io.IOException ie) {
			System.err.println("Could not load context " + contextStr);
			ie.printStackTrace();
		}

		// get context value from parent directly
		if (parentContextMap != null && !parentContextMap.isEmpty()) {
		}

		// Resume: init the resumeUtil
		resumeEntryMethodName = ResumeUtil.getResumeEntryMethodName(resuming_checkpoint_path);
		resumeUtil = new ResumeUtil(resuming_logs_dir_path, isChildJob, rootPid);
		resumeUtil.initCommonInfo(pid, rootPid, fatherPid, projectName, jobName, contextStr, jobVersion);

		List<String> parametersToEncrypt = new java.util.ArrayList<String>();
		// Resume: jobStart
		resumeUtil.addLog("JOB_STARTED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "",
				"", "", "", "", resumeUtil.convertToJsonText(context, parametersToEncrypt));

		if (execStat) {
			try {
				runStat.openSocket(!isChildJob);
				runStat.setAllPID(rootPid, fatherPid, pid, jobName);
				runStat.startThreadStat(clientHost, portStats);
				runStat.updateStatOnJob(RunStat.JOBSTART, fatherNode);
			} catch (java.io.IOException ioException) {
				ioException.printStackTrace();
			}
		}

		java.util.concurrent.ConcurrentHashMap<Object, Object> concurrentHashMap = new java.util.concurrent.ConcurrentHashMap<Object, Object>();
		globalMap.put("concurrentHashMap", concurrentHashMap);

		long startUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		long endUsedMemory = 0;
		long end = 0;

		startTime = System.currentTimeMillis();

		this.globalResumeTicket = true;// to run tPreJob

		this.globalResumeTicket = false;// to run others jobs

		try {
			errorCode = null;
			tFileInputDelimited_1Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tFileInputDelimited_1) {
			globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", -1);

			e_tFileInputDelimited_1.printStackTrace();

		}

		this.globalResumeTicket = true;// to run tPostJob

		end = System.currentTimeMillis();

		if (watch) {
			System.out.println((end - startTime) + " milliseconds");
		}

		endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		if (false) {
			System.out.println(
					(endUsedMemory - startUsedMemory) + " bytes memory increase when running : Job_ETL_Encounters");
		}

		if (execStat) {
			runStat.updateStatOnJob(RunStat.JOBEND, fatherNode);
			runStat.stopThreadStat();
		}
		int returnCode = 0;

		if (errorCode == null) {
			returnCode = status != null && status.equals("failure") ? 1 : 0;
		} else {
			returnCode = errorCode.intValue();
		}
		resumeUtil.addLog("JOB_ENDED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "", "",
				"" + returnCode, "", "", "");

		return returnCode;

	}

	// only for OSGi env
	public void destroy() {

	}

	private java.util.Map<String, Object> getSharedConnections4REST() {
		java.util.Map<String, Object> connections = new java.util.HashMap<String, Object>();

		return connections;
	}

	private void evalParam(String arg) {
		if (arg.startsWith("--resuming_logs_dir_path")) {
			resuming_logs_dir_path = arg.substring(25);
		} else if (arg.startsWith("--resuming_checkpoint_path")) {
			resuming_checkpoint_path = arg.substring(27);
		} else if (arg.startsWith("--parent_part_launcher")) {
			parent_part_launcher = arg.substring(23);
		} else if (arg.startsWith("--watch")) {
			watch = true;
		} else if (arg.startsWith("--stat_port=")) {
			String portStatsStr = arg.substring(12);
			if (portStatsStr != null && !portStatsStr.equals("null")) {
				portStats = Integer.parseInt(portStatsStr);
			}
		} else if (arg.startsWith("--trace_port=")) {
			portTraces = Integer.parseInt(arg.substring(13));
		} else if (arg.startsWith("--client_host=")) {
			clientHost = arg.substring(14);
		} else if (arg.startsWith("--context=")) {
			contextStr = arg.substring(10);
			isDefaultContext = false;
		} else if (arg.startsWith("--father_pid=")) {
			fatherPid = arg.substring(13);
		} else if (arg.startsWith("--root_pid=")) {
			rootPid = arg.substring(11);
		} else if (arg.startsWith("--father_node=")) {
			fatherNode = arg.substring(14);
		} else if (arg.startsWith("--pid=")) {
			pid = arg.substring(6);
		} else if (arg.startsWith("--context_type")) {
			String keyValue = arg.substring(15);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.setContextType(keyValue.substring(0, index),
							replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.setContextType(keyValue.substring(0, index), keyValue.substring(index + 1));
				}

			}

		} else if (arg.startsWith("--context_param")) {
			String keyValue = arg.substring(16);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.put(keyValue.substring(0, index), replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.put(keyValue.substring(0, index), keyValue.substring(index + 1));
				}
			}
		} else if (arg.startsWith("--log4jLevel=")) {
			log4jLevel = arg.substring(13);
		} else if (arg.startsWith("--audit.enabled") && arg.contains("=")) {// for trunjob call
			final int equal = arg.indexOf('=');
			final String key = arg.substring("--".length(), equal);
			System.setProperty(key, arg.substring(equal + 1));
		}
	}

	private static final String NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY = "<TALEND_NULL>";

	private final String[][] escapeChars = { { "\\\\", "\\" }, { "\\n", "\n" }, { "\\'", "\'" }, { "\\r", "\r" },
			{ "\\f", "\f" }, { "\\b", "\b" }, { "\\t", "\t" } };

	private String replaceEscapeChars(String keyValue) {

		if (keyValue == null || ("").equals(keyValue.trim())) {
			return keyValue;
		}

		StringBuilder result = new StringBuilder();
		int currIndex = 0;
		while (currIndex < keyValue.length()) {
			int index = -1;
			// judege if the left string includes escape chars
			for (String[] strArray : escapeChars) {
				index = keyValue.indexOf(strArray[0], currIndex);
				if (index >= 0) {

					result.append(keyValue.substring(currIndex, index + strArray[0].length()).replace(strArray[0],
							strArray[1]));
					currIndex = index + strArray[0].length();
					break;
				}
			}
			// if the left string doesn't include escape chars, append the left into the
			// result
			if (index < 0) {
				result.append(keyValue.substring(currIndex));
				currIndex = currIndex + keyValue.length();
			}
		}

		return result.toString();
	}

	public Integer getErrorCode() {
		return errorCode;
	}

	public String getStatus() {
		return status;
	}

	ResumeUtil resumeUtil = null;
}
/************************************************************************************************
 * 105103 characters generated by Talend Open Studio for Data Integration on the
 * 28 décembre 2025 à 03:21:16 WEST
 ************************************************************************************************/