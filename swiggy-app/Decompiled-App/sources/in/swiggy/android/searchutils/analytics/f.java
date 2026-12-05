package in.swiggy.android.searchutils.analytics;

import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64234a;
    public final String b;

    public /* synthetic */ f(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f64234a = "";
        } else {
            this.f64234a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }
}
