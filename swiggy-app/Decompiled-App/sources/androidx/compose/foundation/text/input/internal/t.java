package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.os.LocaleList;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.appcompat.app.v;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.foundation.text.v0;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import com.newrelic.agent.android.logging.MessageValidator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4826a;
    public final n b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i1 f4829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p0 f4830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r2 f4831g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f4836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r f4837m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f4827c = new v0(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function1 f4828d = new v0(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y f4832h = new y(4, "", a1.b);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.compose.ui.text.input.j f4833i = androidx.compose.ui.text.input.j.f8514g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f4834j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f4835k = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new androidx.compose.foundation.relocation.b(this, 6));

    public t(View view, Function1 function1, n nVar) {
        this.f4826a = view;
        this.b = nVar;
        this.f4837m = new r(function1, nVar);
    }

    public final u a(EditorInfo editorInfo) {
        int i2;
        int i3;
        y yVar = this.f4832h;
        String str = yVar.f8540a.b;
        long j2 = yVar.b;
        androidx.compose.ui.text.input.j jVar = this.f4833i;
        int i4 = jVar.f8518e;
        int i5 = jVar.f8517d;
        boolean z = jVar.f8515a;
        int i6 = 2;
        if (i4 == 1) {
            i2 = z ? 6 : 0;
        } else if (i4 == 0) {
            i2 = 1;
        } else if (i4 == 2) {
            i2 = 2;
        } else if (i4 == 6) {
            i2 = 5;
        } else if (i4 == 5) {
            i2 = 7;
        } else if (i4 == 3) {
            i2 = 3;
        } else if (i4 == 4) {
            i2 = 4;
        } else {
            if (i4 != 7) {
                defpackage.e.f("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i2;
        androidx.compose.ui.text.intl.b bVar = jVar.f8519f;
        if (Intrinsics.e(bVar, androidx.compose.ui.text.intl.b.f8544c)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(b0.q(bVar, 10));
            Iterator it = bVar.f8545a.iterator();
            while (it.hasNext()) {
                arrayList.add(((androidx.compose.ui.text.intl.a) it.next()).f8543a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i5 == 1) {
            i3 = 1;
        } else if (i5 == 2) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i3 = 1;
        } else if (i5 == 3) {
            i3 = 2;
        } else if (i5 == 4) {
            i3 = 3;
        } else if (i5 == 5) {
            i3 = 17;
        } else if (i5 == 6) {
            i3 = 33;
        } else if (i5 == 7) {
            i3 = 129;
        } else if (i5 == 8) {
            i3 = 18;
        } else {
            if (i5 != 9) {
                defpackage.e.f("Invalid Keyboard Type");
                return null;
            }
            i3 = 8194;
        }
        editorInfo.inputType = i3;
        if (!z && (i3 & 1) == 1) {
            editorInfo.inputType = 131072 | i3;
            if (jVar.f8518e == 1) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        int i7 = editorInfo.inputType;
        if ((i7 & 1) == 1) {
            int i8 = jVar.b;
            if (i8 == 1) {
                editorInfo.inputType = i7 | 4096;
            } else if (i8 == 2) {
                editorInfo.inputType = i7 | 8192;
            } else if (i8 == 3) {
                editorInfo.inputType = i7 | 16384;
            }
            if (jVar.f8516c) {
                editorInfo.inputType |= MessageValidator.MAX_MESSAGE_LEN;
            }
        }
        int i9 = a1.f8308c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        androidx.core.view.inputmethod.b.c(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!androidx.compose.foundation.text.handwriting.e.f4742a || i5 == 7 || i5 == 8) {
            androidx.core.view.inputmethod.b.d(editorInfo, false);
        } else {
            androidx.core.view.inputmethod.b.d(editorInfo, true);
            k.b(editorInfo);
        }
        Function1 function1 = s.f4825a;
        if (androidx.emoji2.text.i.d()) {
            androidx.emoji2.text.i.a().i(editorInfo);
        }
        u uVar = new u(this.f4832h, new v(this, i6), this.f4833i.f8516c, this.f4829e, this.f4830f, this.f4831g);
        this.f4834j.add(new WeakReference(uVar));
        return uVar;
    }
}
