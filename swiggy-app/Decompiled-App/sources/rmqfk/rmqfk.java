package rmqfk;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public class rmqfk extends rmqfk.irjuc implements Parcelable {
    public static final Parcelable.Creator<rmqfk> CREATOR = new irjuc();

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public jmjou.jmjou f90956cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public JSONObject f90957irjuc;

    public class irjuc implements Parcelable.Creator<rmqfk> {
        @Override // android.os.Parcelable.Creator
        public final rmqfk createFromParcel(Parcel parcel) {
            return new rmqfk(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final rmqfk[] newArray(int i2) {
            return new rmqfk[i2];
        }
    }

    public rmqfk(Parcel parcel) {
        jmjou.jmjou jmjouVar = (jmjou.jmjou) parcel.readParcelable(rmqfk.class.getClassLoader());
        this.f90956cqqlq = jmjouVar;
        String string = parcel.readString();
        jmjouVar.getClass();
        this.f90957irjuc = jmjou.jmjou.chmha(string);
    }

    public int describeContents() {
        return 0;
    }

    @Override // rmqfk.irjuc
    public JSONObject getJsonObject() {
        return this.f90957irjuc;
    }

    @Override // rmqfk.irjuc
    public jmjou.jmjou getObjectFactory() {
        return this.f90956cqqlq;
    }

    @Override // rmqfk.irjuc, jmjou.rmqfk
    public void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        super.init(jmjouVar, chmhaVar);
        this.f90956cqqlq = jmjouVar;
        if (chmhaVar != null && chmhaVar.containsKey(rmqfk.irjuc.TAG)) {
            this.f90957irjuc = (JSONObject) chmhaVar.get(rmqfk.irjuc.TAG);
        } else {
            getObjectFactory().getClass();
            this.f90957irjuc = new JSONObject();
        }
    }

    public JSONObject toJsonObject() {
        return getJsonObject();
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.f90956cqqlq, i2);
        JSONObject jsonObject = getJsonObject();
        parcel.writeString(jsonObject == null ? jsonObject.toString() : JSONObjectInstrumentation.toString(jsonObject));
    }

    public rmqfk() {
    }
}
