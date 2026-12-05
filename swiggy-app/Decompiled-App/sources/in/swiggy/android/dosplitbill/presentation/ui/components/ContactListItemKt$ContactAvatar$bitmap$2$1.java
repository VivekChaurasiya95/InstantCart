package in.swiggy.android.dosplitbill.presentation.ui.components;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.t1;
import androidx.compose.runtime.u1;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dosplitbill.data.model.Contact;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dosplitbill.presentation.ui.components.ContactListItemKt$ContactAvatar$bitmap$2$1", f = "ContactListItem.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/t1;", "Landroid/graphics/Bitmap;", "", "<anonymous>", "(Landroidx/compose/runtime/t1;)V"}, k = 3, mv = {2, 2, 0})
final class ContactListItemKt$ContactAvatar$bitmap$2$1 extends SuspendLambda implements Function2<t1, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t1 f47307a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f47308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f47309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f47310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Contact f47311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f47312g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactListItemKt$ContactAvatar$bitmap$2$1(boolean z, Context context, Contact contact, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47309d = z;
        this.f47310e = context;
        this.f47311f = contact;
        this.f47312g = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ContactListItemKt$ContactAvatar$bitmap$2$1 contactListItemKt$ContactAvatar$bitmap$2$1 = new ContactListItemKt$ContactAvatar$bitmap$2$1(this.f47309d, this.f47310e, this.f47311f, this.f47312g, dVar);
        contactListItemKt$ContactAvatar$bitmap$2$1.f47308c = obj;
        return contactListItemKt$ContactAvatar$bitmap$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContactListItemKt$ContactAvatar$bitmap$2$1) create((t1) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        t1 t1Var = (t1) this.f47308c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Bitmap bitmap = null;
        if (i2 == 0) {
            l.b(obj);
            if (this.f47309d) {
                this.f47308c = null;
                this.f47307a = t1Var;
                this.b = 1;
                obj = in.swiggy.android.dosplitbill.utils.a.c(this.f47310e, this.f47311f, this.f47312g, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            ((u1) t1Var).setValue(bitmap);
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        t1Var = this.f47307a;
        l.b(obj);
        bitmap = (Bitmap) obj;
        ((u1) t1Var).setValue(bitmap);
        return Unit.f87273a;
    }
}
