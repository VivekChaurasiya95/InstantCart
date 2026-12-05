package krrvc;

import android.annotation.SuppressLint;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import androidx.compose.ui.graphics.b;
import com.phonepe.intent.sdk.api.PhonePe;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import rmqfk.gtgye;

/* JADX INFO: loaded from: classes8.dex */
public final class fffzd extends npzhg {
    public final gtgye jmjou() {
        String str;
        int mcc;
        gtgye gtgyeVar = (gtgye) this.f88742chmha.irjuc(gtgye.class);
        JSONArray jSONArray = new JSONArray();
        if (b.a(irjuc(), "android.permission.ACCESS_COARSE_LOCATION") == 0 || b.a(irjuc(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            try {
                List<CellInfo> allCellInfo = ((TelephonyManager) irjuc().getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)).getAllCellInfo();
                if (allCellInfo != null) {
                    for (int i2 = 0; i2 < allCellInfo.size(); i2++) {
                        JSONObject jSONObject = new JSONObject();
                        CellInfo cellInfo = allCellInfo.get(i2);
                        if (cellInfo instanceof CellInfoGsm) {
                            CellSignalStrengthGsm cellSignalStrength = ((CellInfoGsm) cellInfo).getCellSignalStrength();
                            CellIdentityGsm cellIdentity = ((CellInfoGsm) cellInfo).getCellIdentity();
                            jSONObject.put("cellId", cellIdentity.getCid());
                            jSONObject.put("lac", cellIdentity.getLac());
                            jSONObject.put("dbm", cellSignalStrength.getDbm());
                            jSONObject.put("mnc", cellIdentity.getMnc());
                            mcc = cellIdentity.getMcc();
                        } else {
                            if (cellInfo instanceof CellInfoLte) {
                                CellSignalStrengthLte cellSignalStrength2 = ((CellInfoLte) cellInfo).getCellSignalStrength();
                                CellIdentityLte cellIdentity2 = ((CellInfoLte) cellInfo).getCellIdentity();
                                jSONObject.put("cellId", cellIdentity2.getCi());
                                jSONObject.put("tac", cellIdentity2.getTac());
                                jSONObject.put("dbm", cellSignalStrength2.getDbm());
                                jSONObject.put("mnc", cellIdentity2.getMnc());
                                mcc = cellIdentity2.getMcc();
                            }
                        }
                        jSONObject.put(PaymentConstants.MCC, mcc);
                        jSONArray.put(jSONObject);
                    }
                }
                gtgyeVar.put("success", Boolean.TRUE);
                gtgyeVar.put("values", jSONArray);
                return gtgyeVar;
            } catch (Exception unused) {
                gtgyeVar.put("success", Boolean.FALSE);
                str = "UNKNOWN";
            }
        } else {
            gtgyeVar.put("success", Boolean.FALSE);
            str = "PERMISSION_DENIED";
        }
        gtgyeVar.put(CLConstants.FIELD_ERROR_CODE, str);
        return gtgyeVar;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public final String rmqfk() {
        String iccId = null;
        try {
            if (irjuc() != null) {
                if (b.a(irjuc(), "android.permission.READ_PHONE_STATE") == 0) {
                    List<SubscriptionInfo> activeSubscriptionInfoList = SubscriptionManager.from(irjuc()).getActiveSubscriptionInfoList();
                    if (activeSubscriptionInfoList != null && activeSubscriptionInfoList.size() > 0) {
                        boolean z = true;
                        for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                            if (z) {
                                iccId = subscriptionInfo.getIccId();
                                z = false;
                            } else {
                                iccId = iccId + "," + subscriptionInfo.getIccId();
                            }
                        }
                    }
                } else {
                    iccId = "PERMISSION_DENIED";
                }
            }
        } catch (Exception unused) {
        }
        rcibs.irjuc(PhonePe.TAG, "TEST FRAUD DETECTION ICCID " + iccId);
        return iccId;
    }
}
