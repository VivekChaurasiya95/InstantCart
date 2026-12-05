package in.swiggy.android.dls.utils;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.m;
import in.swiggy.android.dls.j;
import in.swiggy.android.widget.instamart.item.component.u0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.airbnb.lottie.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45332a = 0;
    public final Object b;

    public a(Context context) {
        context.getClass();
        this.b = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    @Override // com.airbnb.lottie.a
    public final Typeface a(String str) {
        Typeface typefaceA;
        int i2 = this.f45332a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) obj;
                if (str != null) {
                    switch (str) {
                        case "Gilroy Black":
                            typefaceA = m.a(context, j.gilroy_black);
                            break;
                        case "Gilroy Regular":
                            typefaceA = m.a(context, j.gilroy_regular);
                            break;
                        case "Proxima Nova Condensed Bold":
                            typefaceA = m.a(context, j.gilroy_bold);
                            break;
                        case "Gilroy Bold":
                            typefaceA = m.a(context, j.gilroy_bold);
                            break;
                        case "Proxima Nova Condensed Medium":
                            typefaceA = m.a(context, j.gilroy_medium);
                            break;
                        case "Proxima Nova Condensed SemiBold":
                            typefaceA = m.a(context, j.gilroy_medium);
                            break;
                        case "Proxima Nova Condensed Extrabold":
                            typefaceA = m.a(context, j.gilroy_black);
                            break;
                        case "Proxima Nova Condensed Black":
                            typefaceA = m.a(context, j.gilroy_black);
                            break;
                        case "Gilroy Medium":
                            typefaceA = m.a(context, j.gilroy_medium);
                            break;
                        default:
                            typefaceA = m.a(context, j.gilroy_regular);
                            break;
                    }
                } else {
                    typefaceA = m.a(context, j.gilroy_regular);
                }
                if (typefaceA != null) {
                    return typefaceA;
                }
                Typeface typeface = Typeface.DEFAULT;
                typeface.getClass();
                return typeface;
            default:
                str.getClass();
                return m.a(((u0) obj).f74104a.getContext(), j.gilroy_medium);
        }
    }

    public a(u0 u0Var) {
        this.b = u0Var;
    }
}
