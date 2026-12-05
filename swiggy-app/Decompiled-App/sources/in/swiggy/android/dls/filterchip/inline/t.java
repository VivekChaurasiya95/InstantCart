package in.swiggy.android.dls.filterchip.inline;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45144a;
    public final /* synthetic */ MoreFilterChip b;

    public /* synthetic */ t(MoreFilterChip moreFilterChip, int i2) {
        this.f45144a = i2;
        this.b = moreFilterChip;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        in.swiggy.android.nux.loginlimit.h hVar;
        String string;
        Editable text;
        String string2;
        int i2 = this.f45144a;
        MoreFilterChip moreFilterChip = this.b;
        switch (i2) {
            case 0:
                int i3 = MoreFilterChip.B;
                p pVarM290getDataModel = moreFilterChip.m290getDataModel();
                hVar = pVarM290getDataModel != null ? pVarM290getDataModel.f45135a : null;
                if (!(hVar instanceof c)) {
                    moreFilterChip.performClick();
                    break;
                } else if (!moreFilterChip.o && !((Boolean) ((c) hVar).f45106k.invoke()).booleanValue()) {
                    moreFilterChip.x();
                    break;
                }
                break;
            default:
                EditText editText = moreFilterChip.f45093m;
                if (editText == null || (text = editText.getText()) == null || (string2 = text.toString()) == null || (string = StringsKt.u0(string2).toString()) == null) {
                    string = "";
                }
                if (!StringsKt.T(string)) {
                    moreFilterChip.shouldCollapse = false;
                    p pVarM290getDataModel2 = moreFilterChip.m290getDataModel();
                    hVar = pVarM290getDataModel2 != null ? pVarM290getDataModel2.f45135a : null;
                    if (hVar instanceof c) {
                        ((c) hVar).f45101f.invoke();
                    }
                    EditText editText2 = moreFilterChip.f45093m;
                    if (editText2 != null) {
                        editText2.setText("");
                    }
                    EditText editText3 = moreFilterChip.f45093m;
                    if (editText3 != null) {
                        editText3.requestFocus();
                    }
                } else {
                    moreFilterChip.v();
                }
                break;
        }
    }
}
