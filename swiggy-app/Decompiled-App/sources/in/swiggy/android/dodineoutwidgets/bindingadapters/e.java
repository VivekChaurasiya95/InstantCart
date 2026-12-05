package in.swiggy.android.dodineoutwidgets.bindingadapters;

import android.widget.LinearLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46540a;
    public final /* synthetic */ LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f46541c;

    public /* synthetic */ e(LinearLayout linearLayout, List list, int i2) {
        this.f46540a = i2;
        this.b = linearLayout;
        this.f46541c = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f46540a) {
            case 0:
                org.slf4j.helpers.g.m(this.b, this.f46541c);
                break;
            default:
                org.slf4j.helpers.g.l(this.b, this.f46541c);
                break;
        }
        return Unit.f87273a;
    }
}
