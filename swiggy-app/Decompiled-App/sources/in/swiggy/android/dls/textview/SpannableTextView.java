package in.swiggy.android.dls.textview;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import in.juspay.hyper.constants.LogCategory;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/dls/textview/SpannableTextView;", "Lin/swiggy/android/dls/textview/DlsTextView;", "", "Lin/swiggy/android/dls/textview/q;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/textview/q;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/textview/q;)V", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SpannableTextView extends DlsTextView {
    public q D;

    public /* synthetic */ SpannableTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public void setDataModel(@NotNull q model) {
        y yVar;
        a aVar;
        model.getClass();
        this.D = model;
        Paint.FontMetricsInt fontMetricsInt = getPaint().getFontMetricsInt();
        int i2 = fontMetricsInt.descent - fontMetricsInt.ascent;
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        List list = model.f45221a;
        boolean z = model.f45223d;
        float f2 = model.f45222c;
        Iterator it = list.iterator();
        while (true) {
            boolean z2 = false;
            if (!it.hasNext()) {
                Context context = getContext();
                context.getClass();
                setText(eVar.a(context));
                Object objFirstOrNull = CollectionsKt.firstOrNull(list);
                o oVar = objFirstOrNull instanceof o ? (o) objFirstOrNull : null;
                if (oVar != null && (yVar = oVar.b) != null) {
                    z2 = yVar.f45229d;
                }
                setAllCaps(z2);
                return;
            }
            p pVar = (p) it.next();
            if (pVar instanceof o) {
                o oVar2 = (o) pVar;
                eVar.i(oVar2.f45220a);
                y yVar2 = oVar2.b;
                if (yVar2 != null) {
                    int i3 = r.f45224a[yVar2.f45228c.ordinal()];
                    if (i3 == 1) {
                        eVar.f();
                    } else if (i3 == 2) {
                        eVar.j();
                    }
                    eVar.h(yVar2.f45227a);
                    eVar.b(yVar2.b);
                }
            } else {
                if (!(pVar instanceof n)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                n nVar = (n) pVar;
                Drawable drawable = nVar.f45218a;
                Integer num = nVar.b;
                if (nVar.f45219c) {
                    aVar = new a(drawable, f2, z);
                } else {
                    float f3 = i2;
                    int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * f3);
                    if (num != null) {
                        drawable.setTint(getContext().getColor(num.intValue()));
                    } else {
                        drawable.setTintList(null);
                    }
                    float f4 = model.b;
                    drawable.setBounds(0, 0, (int) (intrinsicWidth * f4), (int) (f3 * f4));
                    aVar = new a(drawable, f2, z);
                }
                eVar.d(aVar, null, 33);
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public q m294getDataModel() {
        return this.D;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpannableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }
}
