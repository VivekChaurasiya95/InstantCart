package in.swiggy.dls.componentkit.basecrouton.ui;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80224a;
    public final /* synthetic */ CroutonsHalfCard b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f80225c;

    public /* synthetic */ l(CroutonsHalfCard croutonsHalfCard, Function0 function0, int i2) {
        this.f80224a = i2;
        this.b = croutonsHalfCard;
        this.f80225c = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f80224a;
        Function0 function0 = this.f80225c;
        CroutonsHalfCard croutonsHalfCard = this.b;
        switch (i2) {
            case 0:
                int i3 = CroutonsHalfCard.f80194m;
                croutonsHalfCard.m(function0, null);
                break;
            default:
                int i4 = CroutonsHalfCard.f80194m;
                croutonsHalfCard.m(function0, null);
                break;
        }
    }
}
