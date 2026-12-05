package defpackage;

import android.content.Context;
import android.os.Build;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import com.bureau.devicefingerprint.models.devicedataholder.TelecomBaseStationInfo;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f88779a;

    public m1(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-9459368580483L);
        context.getClass();
        this.f88779a = context;
    }

    public final TelecomBaseStationInfo a() {
        String string;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        int lac;
        TelecomBaseStationInfo telecomBaseStationInfo = new TelecomBaseStationInfo(null, null, null, null, null, 31, null);
        try {
            String string2 = Deobfuscator$devicefingerprint$Release.getString(-9493728318851L);
            String string3 = Deobfuscator$devicefingerprint$Release.getString(-9498023286147L);
            String string4 = Deobfuscator$devicefingerprint$Release.getString(-9502318253443L);
            String string5 = Deobfuscator$devicefingerprint$Release.getString(-9506613220739L);
            String string6 = Deobfuscator$devicefingerprint$Release.getString(-9510908188035L);
            Object systemService = this.f88779a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-9515203155331L));
            if (systemService == null) {
                throw new NullPointerException(Deobfuscator$devicefingerprint$Release.getString(-9540972959107L));
            }
            List<CellInfo> allCellInfo = ((TelephonyManager) systemService).getAllCellInfo();
            if (allCellInfo != null && !allCellInfo.isEmpty()) {
                CellInfo cellInfo = allCellInfo.get(0);
                if (cellInfo instanceof CellInfoWcdma) {
                    CellIdentityWcdma cellIdentity = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    Deobfuscator$devicefingerprint$Release.getString(-9850210604419L);
                    cellIdentity.getClass();
                    string = Deobfuscator$devicefingerprint$Release.getString(-9970469688707L);
                    if (Build.VERSION.SDK_INT >= 28) {
                        strValueOf = cellIdentity.getMccString();
                        if (strValueOf == null) {
                            strValueOf = Deobfuscator$devicefingerprint$Release.getString(-9991944525187L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-10000534459779L);
                        }
                        strValueOf2 = cellIdentity.getMncString();
                        if (strValueOf2 == null) {
                            strValueOf2 = Deobfuscator$devicefingerprint$Release.getString(-10150858315139L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-10159448249731L);
                        }
                    } else {
                        strValueOf = String.valueOf(cellIdentity.getMcc());
                        strValueOf2 = String.valueOf(cellIdentity.getMnc());
                    }
                    strValueOf3 = String.valueOf(cellIdentity.getCid());
                    lac = cellIdentity.getLac();
                } else if (cellInfo instanceof CellInfoLte) {
                    CellIdentityLte cellIdentity2 = ((CellInfoLte) cellInfo).getCellIdentity();
                    Deobfuscator$devicefingerprint$Release.getString(-10309772105091L);
                    cellIdentity2.getClass();
                    string = Deobfuscator$devicefingerprint$Release.getString(-10430031189379L);
                    if (Build.VERSION.SDK_INT >= 28) {
                        strValueOf = cellIdentity2.getMccString();
                        if (strValueOf == null) {
                            strValueOf = Deobfuscator$devicefingerprint$Release.getString(-10447211058563L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-10455800993155L);
                        }
                        strValueOf2 = cellIdentity2.getMncString();
                        if (strValueOf2 == null) {
                            strValueOf2 = Deobfuscator$devicefingerprint$Release.getString(-10597534913923L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-10606124848515L);
                        }
                    } else {
                        strValueOf = String.valueOf(cellIdentity2.getMcc());
                        strValueOf2 = String.valueOf(cellIdentity2.getMnc());
                    }
                    strValueOf3 = String.valueOf(cellIdentity2.getCi());
                    lac = cellIdentity2.getTac();
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellIdentityGsm cellIdentity3 = ((CellInfoGsm) cellInfo).getCellIdentity();
                    Deobfuscator$devicefingerprint$Release.getString(-10747858769283L);
                    cellIdentity3.getClass();
                    string = Deobfuscator$devicefingerprint$Release.getString(-10868117853571L);
                    if (Build.VERSION.SDK_INT >= 28) {
                        strValueOf = cellIdentity3.getMccString();
                        if (strValueOf == null) {
                            strValueOf = Deobfuscator$devicefingerprint$Release.getString(-10885297722755L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-10893887657347L);
                        }
                        strValueOf2 = cellIdentity3.getMncString();
                        if (strValueOf2 == null) {
                            strValueOf2 = Deobfuscator$devicefingerprint$Release.getString(-11035621578115L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-11044211512707L);
                        }
                    } else {
                        strValueOf = String.valueOf(cellIdentity3.getMcc());
                        strValueOf2 = String.valueOf(cellIdentity3.getMnc());
                    }
                    strValueOf3 = String.valueOf(cellIdentity3.getCid());
                    lac = cellIdentity3.getLac();
                }
                string6 = string;
                string2 = strValueOf;
                string3 = strValueOf2;
                string4 = strValueOf3;
                string5 = String.valueOf(lac);
            }
            return new TelecomBaseStationInfo(string6, string2, string3, string5, string4);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return telecomBaseStationInfo;
        }
    }
}
