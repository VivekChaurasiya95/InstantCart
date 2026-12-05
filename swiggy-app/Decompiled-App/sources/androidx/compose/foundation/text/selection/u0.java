package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.i1;
import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5219a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5221d;

    public /* synthetic */ u0(int i2, Object obj, Object obj2, Object obj3) {
        this.f5219a = i2;
        this.b = obj;
        this.f5220c = obj2;
        this.f5221d = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        i1 i1Var;
        int i2 = this.f5219a;
        Object obj2 = this.f5221d;
        Object obj3 = this.f5220c;
        Object obj4 = this.b;
        final int i3 = 0;
        final int i4 = 1;
        switch (i2) {
            case 0:
                final p0 p0Var = (p0) obj4;
                final kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj3;
                Context context = (Context) obj2;
                androidx.compose.foundation.text.contextmenu.builder.a aVar = (androidx.compose.foundation.text.contextmenu.builder.a) obj;
                aVar.a();
                TextContextMenuItems textContextMenuItems = TextContextMenuItems.Cut;
                boolean z = (androidx.compose.ui.text.a1.c(p0Var.o().b) || !p0Var.k() || p0Var.f5198g == null) ? false : true;
                final Function0 function0 = null;
                final TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1 textFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1 = new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1(p0Var, null);
                final Function0 function1 = new Function0() { // from class: androidx.compose.foundation.text.selection.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        kotlinx.coroutines.n.w(d0Var, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1(textFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1, null), 1);
                        return Unit.f87273a;
                    }
                };
                Resources resources = context.getResources();
                Function1 function2 = new Function1() { // from class: androidx.compose.foundation.text.selection.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj5;
                        function1.invoke();
                        Function0 function3 = function0;
                        if (function3 != null ? ((Boolean) function3.invoke()).booleanValue() : true) {
                            gVar.close();
                        }
                        return Unit.f87273a;
                    }
                };
                if (z) {
                    org.slf4j.helpers.g.G(aVar, textContextMenuItems.getKey(), resources.getString(textContextMenuItems.getStringId()), textContextMenuItems.getDrawableId(), function2);
                }
                TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.Copy;
                boolean z2 = (androidx.compose.ui.text.a1.c(p0Var.o().b) || p0Var.f5198g == null) ? false : true;
                final TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2 textFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2 = new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2(p0Var, null);
                final Function0 function3 = new Function0() { // from class: androidx.compose.foundation.text.selection.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        kotlinx.coroutines.n.w(d0Var, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1(textFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2, null), 1);
                        return Unit.f87273a;
                    }
                };
                Resources resources2 = context.getResources();
                Function1 function4 = new Function1() { // from class: androidx.compose.foundation.text.selection.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj5;
                        function3.invoke();
                        Function0 function5 = function0;
                        if (function5 != null ? ((Boolean) function5.invoke()).booleanValue() : true) {
                            gVar.close();
                        }
                        return Unit.f87273a;
                    }
                };
                if (z2) {
                    org.slf4j.helpers.g.G(aVar, textContextMenuItems2.getKey(), resources2.getString(textContextMenuItems2.getStringId()), textContextMenuItems2.getDrawableId(), function4);
                }
                TextContextMenuItems textContextMenuItems3 = TextContextMenuItems.Paste;
                boolean z3 = p0Var.k() && ((Boolean) ((w2) p0Var.w).getValue()).booleanValue() && p0Var.f5198g != null;
                final TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3 textFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3 = new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3(p0Var, null);
                final Function0 function5 = new Function0() { // from class: androidx.compose.foundation.text.selection.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        kotlinx.coroutines.n.w(d0Var, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1(textFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3, null), 1);
                        return Unit.f87273a;
                    }
                };
                Resources resources3 = context.getResources();
                Function1 function6 = new Function1() { // from class: androidx.compose.foundation.text.selection.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj5;
                        function5.invoke();
                        Function0 function7 = function0;
                        if (function7 != null ? ((Boolean) function7.invoke()).booleanValue() : true) {
                            gVar.close();
                        }
                        return Unit.f87273a;
                    }
                };
                if (z3) {
                    org.slf4j.helpers.g.G(aVar, textContextMenuItems3.getKey(), resources3.getString(textContextMenuItems3.getStringId()), textContextMenuItems3.getDrawableId(), function6);
                }
                TextContextMenuItems textContextMenuItems4 = TextContextMenuItems.SelectAll;
                boolean z4 = androidx.compose.ui.text.a1.d(p0Var.o().b) != p0Var.o().f8540a.b.length();
                final Function0 function7 = new Function0() { // from class: androidx.compose.foundation.text.selection.x0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i3;
                        p0 p0Var2 = p0Var;
                        switch (i5) {
                            case 0:
                                return Boolean.valueOf(!p0Var2.A);
                            case 1:
                                androidx.compose.ui.text.input.y yVarE = p0.e(p0Var2.o().f8540a, com.facebook.appevents.j.e(0, p0Var2.o().f8540a.b.length()));
                                p0Var2.f5194c.invoke(yVarE);
                                long j2 = yVarE.b;
                                p0Var2.v = new androidx.compose.ui.text.a1(j2);
                                p0Var2.t = androidx.compose.ui.text.input.y.a(p0Var2.t, null, j2, 5);
                                p0Var2.h(true);
                                return Unit.f87273a;
                            default:
                                Function0 function8 = p0Var2.f5197f;
                                if (function8 != null) {
                                    function8.invoke();
                                }
                                return Unit.f87273a;
                        }
                    }
                };
                final Function0 function8 = new Function0() { // from class: androidx.compose.foundation.text.selection.x0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        p0 p0Var2 = p0Var;
                        switch (i5) {
                            case 0:
                                return Boolean.valueOf(!p0Var2.A);
                            case 1:
                                androidx.compose.ui.text.input.y yVarE = p0.e(p0Var2.o().f8540a, com.facebook.appevents.j.e(0, p0Var2.o().f8540a.b.length()));
                                p0Var2.f5194c.invoke(yVarE);
                                long j2 = yVarE.b;
                                p0Var2.v = new androidx.compose.ui.text.a1(j2);
                                p0Var2.t = androidx.compose.ui.text.input.y.a(p0Var2.t, null, j2, 5);
                                p0Var2.h(true);
                                return Unit.f87273a;
                            default:
                                Function0 function9 = p0Var2.f5197f;
                                if (function9 != null) {
                                    function9.invoke();
                                }
                                return Unit.f87273a;
                        }
                    }
                };
                Resources resources4 = context.getResources();
                Function1 function9 = new Function1() { // from class: androidx.compose.foundation.text.selection.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj5;
                        function8.invoke();
                        Function0 function10 = function7;
                        if (function10 != null ? ((Boolean) function10.invoke()).booleanValue() : true) {
                            gVar.close();
                        }
                        return Unit.f87273a;
                    }
                };
                if (z4) {
                    org.slf4j.helpers.g.G(aVar, textContextMenuItems4.getKey(), resources4.getString(textContextMenuItems4.getStringId()), textContextMenuItems4.getDrawableId(), function9);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    TextContextMenuItems textContextMenuItems5 = TextContextMenuItems.Autofill;
                    if (p0Var.k() && androidx.compose.ui.text.a1.c(p0Var.o().b)) {
                        i3 = 1;
                    }
                    final int i5 = 2;
                    final Function0 function10 = new Function0() { // from class: androidx.compose.foundation.text.selection.x0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = i5;
                            p0 p0Var2 = p0Var;
                            switch (i6) {
                                case 0:
                                    return Boolean.valueOf(!p0Var2.A);
                                case 1:
                                    androidx.compose.ui.text.input.y yVarE = p0.e(p0Var2.o().f8540a, com.facebook.appevents.j.e(0, p0Var2.o().f8540a.b.length()));
                                    p0Var2.f5194c.invoke(yVarE);
                                    long j2 = yVarE.b;
                                    p0Var2.v = new androidx.compose.ui.text.a1(j2);
                                    p0Var2.t = androidx.compose.ui.text.input.y.a(p0Var2.t, null, j2, 5);
                                    p0Var2.h(true);
                                    return Unit.f87273a;
                                default:
                                    Function0 function11 = p0Var2.f5197f;
                                    if (function11 != null) {
                                        function11.invoke();
                                    }
                                    return Unit.f87273a;
                            }
                        }
                    };
                    Resources resources5 = context.getResources();
                    Function1 function11 = new Function1() { // from class: androidx.compose.foundation.text.selection.z0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj5;
                            function10.invoke();
                            Function0 function12 = function0;
                            if (function12 != null ? ((Boolean) function12.invoke()).booleanValue() : true) {
                                gVar.close();
                            }
                            return Unit.f87273a;
                        }
                    };
                    if (i3 != 0) {
                        org.slf4j.helpers.g.G(aVar, textContextMenuItems5.getKey(), resources5.getString(textContextMenuItems5.getStringId()), textContextMenuItems5.getDrawableId(), function11);
                    }
                }
                aVar.a();
                break;
            default:
                com.bumptech.glide.manager.q qVar = (com.bumptech.glide.manager.q) obj4;
                defpackage.e eVar = (defpackage.e) obj3;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj2;
                androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) obj;
                long j2 = qVar2.f7555c;
                p0 p0Var2 = (p0) qVar.f15518d;
                if (p0Var2.l() && p0Var2.o().f8540a.b.length() != 0 && (i1Var = p0Var2.f5195d) != null && i1Var.d() != null) {
                    qVar.g(p0Var2.o(), j2, false, eVar);
                    i3 = 1;
                }
                if (i3 != 0) {
                    qVar2.a();
                    ref$BooleanRef.f87424a = true;
                }
                break;
        }
        return Unit.f87273a;
    }
}
