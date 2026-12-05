package e;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import f.b;
import f.e;
import f.f;
import f.l;
import j$.util.DesugarTimeZone;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractDataObject {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f27404j = {"Id", "AppId", "UserCode", "DeviceCode", "VerificationUri", "Interval", "CreationTime", "ExpirationTime", "Scopes"};
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URI f27406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Date f27408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Date f27409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String[] f27411i;

    public a(String str, String str2, String str3, URI uri, int i2, Date date, Date date2, String[] strArr) {
        this.f27410h = str;
        this.b = str2;
        this.f27405c = str3;
        this.f27406d = uri;
        this.f27407e = i2;
        this.f27408f = f.d(date);
        this.f27409g = f.d(date2);
        this.f27411i = strArr;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final v0 c(Context context) {
        return e.J(context);
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final ContentValues e(Context context) throws l {
        ContentValues contentValues = new ContentValues();
        int i2 = f.b;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        String[] strArr = f27404j;
        contentValues.put(strArr[1], this.f27410h);
        contentValues.put(strArr[2], this.b);
        String str = strArr[3];
        int i3 = f.a.f27418d;
        String strQ = this.f27405c;
        if (context != null) {
            try {
                strQ = b.z(context).q(strQ);
            } catch (Exception e2) {
                throw new l(e2);
            }
        }
        contentValues.put(str, strQ);
        contentValues.put(strArr[4], this.f27406d.toString());
        contentValues.put(strArr[5], Integer.valueOf(this.f27407e));
        contentValues.put(strArr[6], simpleDateFormat.format(this.f27408f));
        contentValues.put(strArr[7], simpleDateFormat.format(this.f27409g));
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        while (true) {
            String[] strArr2 = this.f27411i;
            if (i4 >= strArr2.length) {
                contentValues.put(strArr[8], sb.toString());
                return contentValues;
            }
            sb.append(strArr2[i4]);
            if (i4 < strArr2.length - 1) {
                sb.append(",");
            }
            i4++;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Serializable, java.lang.String[]] */
    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            if (TextUtils.equals(this.f27410h, aVar.f27410h) && TextUtils.equals(this.b, aVar.b) && TextUtils.equals(this.f27405c, aVar.f27405c) && AbstractDataObject.b(this.f27406d, aVar.f27406d) && Integer.valueOf(this.f27407e).equals(Integer.valueOf(aVar.f27407e)) && AbstractDataObject.b(this.f27408f, aVar.f27408f) && AbstractDataObject.b(this.f27409g, aVar.f27409g) && AbstractDataObject.b(this.f27411i, aVar.f27411i)) {
                return true;
            }
        }
        return false;
    }
}
