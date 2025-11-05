
import java.sql.Date;

public class KLTN<T extends Student, V> implements Comparable {

    private T student;
    private V supporter;

    private String topic;
    private Date startDate;
    private Date endDate;

    public KLTN() {
    }

    public KLTN(T student, V supporter, String topic) {
        this.student = student;
        this.supporter = supporter;
        this.topic = topic;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Override
    public int compareTo(Object o) {
        KLTN other = (KLTN) o;
        String str1 = this.topic;
        String str2 = other.topic;
        int i = 0;
        int j = 0;
        while (i < str1.length() && j < str2.length()) {
            if (str1.charAt(i) < str2.charAt(j)) {
                return -1;
            } else if (str1.charAt(i) > str2.charAt(j)) {
                return 1;
            }
            i++;
            j++;
        }
        if (i < str1.length()) {
            return 1;
        } else if (j < str2.length()) {
            return -1;
        }
        return 0;
    }

    public T getStudent() {
        return student;
    }

    public void setStudent(T student) {
        this.student = student;
    }

    public V getSupporter() {
        return supporter;
    }

    public void setSupporter(V supporter) {
        this.supporter = supporter;
    }

    @Override
    public String toString() {
        return "KLTN [student=" + student.toString() + ", supporter=" + supporter.toString() + ", topic=" + topic + "]";
    }

}
