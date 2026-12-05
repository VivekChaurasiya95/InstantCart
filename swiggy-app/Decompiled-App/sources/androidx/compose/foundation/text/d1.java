package androidx.compose.foundation.text;

import android.text.Spanned;
import java.text.BreakIterator;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.mvvm.home.e1 f4686a = new in.swiggy.android.mvvm.home.e1(new c1());
    public static final int b = 9;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4687c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4688d = 12;

    public static final void a(androidx.compose.ui.text.d dVar, String str, String str2) {
        if (str2.length() <= 0) {
            androidx.compose.foundation.internal.a.a("alternateText can't be an empty string.");
        }
        dVar.g("androidx.compose.foundation.text.inlineContent", str);
        dVar.c(str2);
        dVar.e();
    }

    public static final Object b(androidx.compose.ui.input.pointer.v vVar, q1 q1Var, kotlin.coroutines.d dVar) throws Throwable {
        Object objK = kotlinx.coroutines.n.k(new LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2(vVar, q1Var, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    public static final boolean c(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, org.jose4j.jwa.e] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final int d(int i2, String str) {
        ?? r5;
        ?? r6;
        int spanEnd;
        androidx.emoji2.text.i iVarF = f();
        Integer num = null;
        if (iVarF != null) {
            in.swiggy.android.feature.logout.a.o(iVarF.c() == 1, "Not initialized yet");
            in.swiggy.android.feature.logout.a.n(str, "charSequence cannot be null");
            ?? r4 = iVarF.f10575e.b;
            r4.getClass();
            if (i2 < 0 || i2 >= str.length()) {
                r6 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                androidx.emoji2.text.x[] xVarArr = (androidx.emoji2.text.x[]) spanned.getSpans(i2, i2 + 1, androidx.emoji2.text.x.class);
                if (xVarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(xVarArr[0]);
                    r6 = str;
                } else {
                    ?? r7 = str;
                    spanEnd = ((androidx.emoji2.text.p) r4.D(r7, Math.max(0, i2 - 16), Math.min(str.length(), i2 + 16), Integer.MAX_VALUE, true, new androidx.emoji2.text.p(i2))).f10586c;
                    r6 = r7;
                }
            } else {
                ?? r8 = str;
                spanEnd = ((androidx.emoji2.text.p) r4.D(r8, Math.max(0, i2 - 16), Math.min(str.length(), i2 + 16), Integer.MAX_VALUE, true, new androidx.emoji2.text.p(i2))).f10586c;
                r6 = r8;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r5 = r6;
            if (spanEnd != -1) {
                num = numValueOf;
                r5 = r6;
            }
        } else {
            r5 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r5);
        return characterInstance.following(i2);
    }

    public static final int e(int i2, String str) {
        androidx.emoji2.text.i iVarF = f();
        Integer num = null;
        if (iVarF != null) {
            Integer numValueOf = Integer.valueOf(iVarF.b(Math.max(0, i2 - 1), str));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i2);
    }

    public static final androidx.emoji2.text.i f() {
        if (!androidx.emoji2.text.i.d()) {
            return null;
        }
        androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
        if (iVarA.c() == 1) {
            return iVarA;
        }
        return null;
    }
}
