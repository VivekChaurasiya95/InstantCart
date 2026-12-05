package in.swiggy.android.composer.feature.customisationsheets.data;

import android.text.SpannableString;
import androidx.compose.runtime.h1;
import androidx.databinding.ObservableField;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37848a;
    public final SpannableString b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f37849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f37851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f37854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f37855i;

    public a(String str, SpannableString spannableString, h1 h1Var, String str2, ObservableField observableField, boolean z, boolean z2, Function0 function0, boolean z3) {
        str.getClass();
        str2.getClass();
        this.f37848a = str;
        this.b = spannableString;
        this.f37849c = h1Var;
        this.f37850d = str2;
        this.f37851e = observableField;
        this.f37852f = z;
        this.f37853g = z2;
        this.f37854h = function0;
        this.f37855i = z3;
    }

    public final List a() {
        return StringsKt__StringsKt.split$default(this.f37848a, new String[]{", "}, false, 0, 6, null);
    }
}
