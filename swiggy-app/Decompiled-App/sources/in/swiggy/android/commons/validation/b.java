package in.swiggy.android.commons.validation;

import android.text.TextUtils;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str) {
        super(str);
        this.b = 2;
        str.getClass();
    }

    @Override // in.swiggy.android.commons.validation.a
    public final String a() {
        switch (this.b) {
            case 0:
                return this.f32045a;
            case 1:
                return this.f32045a;
            case 2:
                String str = this.f32045a;
                str.getClass();
                return str;
            case 3:
                String str2 = this.f32045a;
                str2.getClass();
                return str2;
            default:
                String str3 = this.f32045a;
                str3.getClass();
                return str3;
        }
    }

    @Override // in.swiggy.android.commons.validation.a
    public final boolean b(Object obj) {
        String string;
        switch (this.b) {
            case 0:
                String str = (String) obj;
                if (com.bumptech.glide.d.a0(str)) {
                    return false;
                }
                return Pattern.compile("[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]+", 2).matcher(str.trim()).matches();
            case 1:
                if (obj != null) {
                    if (!(obj instanceof Float)) {
                        if (!(obj instanceof Integer)) {
                            if (obj instanceof String) {
                                return true ^ com.bumptech.glide.d.a0(((String) obj).trim());
                            }
                            return true;
                        }
                        if (((Integer) obj).intValue() > 0) {
                            return true;
                        }
                    } else if (((Float) obj).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        return true;
                    }
                }
                return false;
            case 2:
                Boolean boolValueOf = null;
                if (!TextUtils.isEmpty(obj != null ? obj.toString() : null)) {
                    if (obj != null && (string = obj.toString()) != null) {
                        boolValueOf = Boolean.valueOf(new Regex("\\d{6}").f(string));
                    }
                    if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                        return true;
                    }
                }
                return false;
            case 3:
                if (obj instanceof String) {
                    return Pattern.compile("^[\\p{L} ]+$", 2).matcher((String) obj).find();
                }
                return false;
            default:
                String str2 = (String) obj;
                if (str2 != null) {
                    for (int i2 = 0; i2 < str2.length(); i2++) {
                        char cCharAt = str2.charAt(i2);
                        if (Character.isDigit(cCharAt) || cCharAt == '-' || cCharAt == '+') {
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, boolean z) {
        super(str);
        this.b = 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, int i2) {
        super(str);
        this.b = i2;
    }
}
