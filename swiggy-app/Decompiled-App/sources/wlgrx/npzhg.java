package wlgrx;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import krrvc.rcibs;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class npzhg extends rmqfk.rmqfk {
    public static final Parcelable.Creator<npzhg> CREATOR = new irjuc();

    public class irjuc implements Parcelable.Creator<npzhg> {
        @Override // android.os.Parcelable.Creator
        public final npzhg createFromParcel(Parcel parcel) {
            return new npzhg(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final npzhg[] newArray(int i2) {
            return new npzhg[i2];
        }
    }

    public npzhg() {
    }

    @Override // rmqfk.rmqfk, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    public final ArrayList irjuc() {
        rmqfk.cqqlq cqqlqVar;
        getObjectFactory().getClass();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray = (JSONArray) rmqfk.irjuc.get((JSONObject) get("data"), "filteredUpiApps");
        } catch (Exception e2) {
            rcibs.irjuc("RedirectResponse", e2.getMessage(), e2);
        }
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = (JSONObject) rmqfk.irjuc.get(jSONArray, i2);
                if (jSONObject != null && (cqqlqVar = (rmqfk.cqqlq) rmqfk.irjuc.fromJsonString(JSONObjectInstrumentation.toString(jSONObject), getObjectFactory(), rmqfk.cqqlq.class)) != null) {
                    Boolean bool = (Boolean) cqqlqVar.get("enabled");
                    if (bool == null ? true : bool.booleanValue()) {
                        arrayList.add(cqqlqVar);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // rmqfk.rmqfk, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
    }

    public npzhg(Parcel parcel) {
        super(parcel);
    }
}
