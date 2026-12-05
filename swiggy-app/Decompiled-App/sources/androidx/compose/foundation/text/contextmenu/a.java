package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import androidx.compose.ui.text.a1;
import kotlin.Unit;
import kotlin.jvm.functions.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4581a;

    @Override // kotlin.jvm.functions.e
    public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean z;
        switch (this.f4581a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                long j2 = ((a1) obj5).f8309a;
                String string = ((CharSequence) obj4).subSequence(a1.f(j2), a1.e(j2)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                return Unit.f87273a;
            case 1:
                String str = (String) obj;
                in.swiggy.android.composer.common.generictextfield.data.a aVar = (in.swiggy.android.composer.common.generictextfield.data.a) obj2;
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                str.getClass();
                aVar.getClass();
                boolean z2 = true;
                boolean z3 = false;
                boolean z4 = str.length() < aVar.f37691a.length();
                boolean z5 = TextUtils.isDigitsOnly(str) && (str.length() == 0 || str.charAt(0) != '0') && str.length() <= aVar.f37694e;
                if (!z4) {
                    int length = str.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i2));
                            if (Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                                z = true;
                            } else {
                                i2++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    z2 = true ^ z;
                }
                if (zBooleanValue2) {
                    if (zBooleanValue3) {
                        z3 = z5;
                    } else if (zBooleanValue4) {
                        z3 = z2;
                    }
                }
                return Boolean.valueOf(z3);
            default:
                ((Integer) obj2).getClass();
                ((Float) obj3).getClass();
                ((Integer) obj4).getClass();
                ((String) obj).getClass();
                return Unit.f87273a;
        }
    }
}
