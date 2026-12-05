package in.swiggy.android.systemcheck.databinding;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.systemcheck.d;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray z;
    public final DlsTextView w;
    public in.swiggy.android.systemcheck.ui.a x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(d.ivTamper, 2);
        sparseIntArray.put(d.startGuideline, 3);
        sparseIntArray.put(d.endGuideline, 4);
        sparseIntArray.put(d.tvTitle, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.y = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.systemcheck.ui.a) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        List list;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.systemcheck.ui.a aVar = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            list = null;
            i2 = 0;
            i3 = 0;
        } else {
            i2 = aVar.f66139f;
            list = aVar.f66138e;
            i3 = aVar.f66137d;
        }
        if (j3 != 0) {
            DlsTextView dlsTextView = this.w;
            dlsTextView.getClass();
            list.getClass();
            String string = dlsTextView.getContext().getString(i2);
            string.getClass();
            SpannableString spannableString = new SpannableString(string);
            int color = dlsTextView.getContext().getColor(i3);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(dlsTextView.getContext(), q.TextAppearance_Swiggy_Button3);
                String string2 = dlsTextView.getContext().getString(iIntValue);
                string2.getClass();
                int iR = StringsKt.R(string, string2, 0, false, 6);
                int length = string2.length() + iR;
                spannableString.setSpan(textAppearanceSpan, iR, length, 33);
                spannableString.setSpan(new ForegroundColorSpan(color), iR, length, 33);
            }
            dlsTextView.setText(spannableString);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
