package androidx.databinding.adapters;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.i;
import in.swiggy.android.commonapp.databinding.d;
import in.swiggy.android.feature.filters.viewmodel.h;
import in.swiggy.android.mvvm.viewmodels.address.g;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f10114a;
    public final /* synthetic */ i b;

    public c(d dVar, i iVar) {
        this.f10114a = dVar;
        this.b = iVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        ObservableArrayList observableArrayList;
        d dVar = this.f10114a;
        if (dVar != null) {
            switch (dVar.f31318a) {
                case 0:
                    ((h) dVar.b).w4(charSequence);
                    break;
                case 1:
                    ((g) dVar.b).Y3(charSequence);
                    break;
                case 2:
                    in.swiggy.android.feature.rating.viewmodel.i iVar = (in.swiggy.android.feature.rating.viewmodel.i) dVar.b;
                    iVar.getClass();
                    charSequence.getClass();
                    iVar.f50034c = in.swiggy.android.feature.rating.viewmodel.g.a(iVar.f50034c, null, charSequence.toString(), 191);
                    iVar.f50039h.invoke(charSequence.toString());
                    break;
                case 3:
                    in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = (in.swiggy.android.feature.offers.newsortfilter.viewmodel.c) dVar.b;
                    cVar.getClass();
                    charSequence.getClass();
                    cVar.K = StringsKt.u0(charSequence.toString()).toString();
                    cVar.v4();
                    ObservableBoolean observableBoolean = cVar.M;
                    if ((StringsKt.T(cVar.K) && cVar.K.length() == 0) || !((observableArrayList = cVar.O) == null || observableArrayList.isEmpty())) {
                        observableBoolean.f(false);
                    } else {
                        observableBoolean.f(true);
                        String string = cVar.f4().getString(in.swiggy.android.filters.h.sort_filter_cuisine_empty_state_text);
                        cVar.N.f(string + "\"" + cVar.K + "\"");
                    }
                    break;
                case 4:
                    in.swiggy.android.instamart_widgets.instamartfeedback.b bVar = (in.swiggy.android.instamart_widgets.instamartfeedback.b) dVar.b;
                    bVar.getClass();
                    charSequence.getClass();
                    int length = charSequence.toString().length();
                    ObservableField observableField = bVar.B;
                    if (length != 0) {
                        observableField.f(Boolean.TRUE);
                    } else {
                        observableField.f(Boolean.FALSE);
                    }
                    break;
                default:
                    in.swiggy.android.searchresults.instamartfeedback.d dVar2 = (in.swiggy.android.searchresults.instamartfeedback.d) dVar.b;
                    dVar2.getClass();
                    charSequence.getClass();
                    int length2 = charSequence.toString().length();
                    ObservableField observableField2 = dVar2.o;
                    if (length2 != 0) {
                        observableField2.f(Boolean.TRUE);
                    } else {
                        observableField2.f(Boolean.FALSE);
                    }
                    break;
            }
        }
        i iVar2 = this.b;
        if (iVar2 != null) {
            iVar2.b();
        }
    }
}
