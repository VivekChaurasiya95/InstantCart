package in.swiggy.android.searchsuggestion.commons;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.moengage.pushbase.model.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f64169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f64170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f64171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f64172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f64173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f64174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f64175k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ArrayList arrayList, String str9, int i2) {
        super(str, str2, str4, 2);
        str5 = (i2 & 16) != 0 ? null : str5;
        str7 = (i2 & 64) != 0 ? null : str7;
        str8 = (i2 & 128) != 0 ? null : str8;
        arrayList = (i2 & 256) != 0 ? null : arrayList;
        str9 = (i2 & 512) != 0 ? null : str9;
        str.getClass();
        str2.getClass();
        this.f64169e = str3;
        this.f64170f = str5;
        this.f64171g = str6;
        this.f64172h = str7;
        this.f64173i = str8;
        this.f64174j = arrayList;
        this.f64175k = str9;
    }
}
