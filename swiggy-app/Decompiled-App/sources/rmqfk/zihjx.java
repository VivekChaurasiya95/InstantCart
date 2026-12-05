package rmqfk;

import android.content.Intent;
import android.os.Bundle;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class zihjx {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public String f90958chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public String f90959cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public String f90960irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public String f90961jmjou;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public String f90962rmqfk;

    public static zihjx irjuc(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            krrvc.rcibs.cqqlq("IntentResponse", "intent is null or empty");
            return null;
        }
        zihjx zihjxVar = new zihjx();
        Bundle extras = intent.getExtras();
        zihjxVar.f90960irjuc = extras.getString("response");
        zihjxVar.f90959cqqlq = extras.getString("Status");
        zihjxVar.f90962rmqfk = extras.getString("responseCode");
        zihjxVar.f90961jmjou = extras.getString(CLConstants.SALT_FIELD_TXN_ID);
        zihjxVar.f90958chmha = extras.getString("txnRef");
        krrvc.rcibs.irjuc("IntentResponse", "IntentResponse = {" + zihjxVar.toString() + "}");
        return zihjxVar;
    }

    public final String toString() {
        return "response:" + this.f90960irjuc + " :: status:" + this.f90959cqqlq + " :: txnRef: " + this.f90958chmha + " :: txnId" + this.f90961jmjou + " :: responseCode" + this.f90962rmqfk;
    }
}
