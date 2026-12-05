package in.swiggy.android.swiggylynx.ui.fragment;

import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65946a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f65946a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f65946a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h hVar = LynxFragment.Companion;
                ((LynxFragment) obj).e0();
                break;
            case 1:
                h hVar2 = LynxFragment.Companion;
                ((LynxFragment) obj).e0();
                break;
            default:
                h hVar3 = LynxFragment.Companion;
                ((in.swiggy.android.payment.utility.placeorder.e) obj).invoke();
                break;
        }
    }
}
