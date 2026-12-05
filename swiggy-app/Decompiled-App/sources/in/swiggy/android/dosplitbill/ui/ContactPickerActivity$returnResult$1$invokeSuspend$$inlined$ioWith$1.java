package in.swiggy.android.dosplitbill.ui;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.util.Base64;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.swiggylynx.model.address.contacts.ContactData;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dosplitbill.ui.ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1", f = "ContactPickerActivity.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends ContactData>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47348a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ContactPickerActivity f47349c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1(ContactPickerActivity contactPickerActivity, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f47349c = contactPickerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1 contactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1 = new ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1(this.f47349c, this.b, dVar);
        contactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1.f47348a = obj;
        return contactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        List<Contact> list = this.b;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (Contact contact : list) {
            String str = contact.b;
            String str2 = contact.f47279c;
            String strM = com.airbnb.lottie.compose.a.m("[^0-9]", str2, "");
            if (strM.length() != 0) {
                str2 = strM;
            }
            ContentResolver contentResolver = this.f47349c.getContentResolver();
            contentResolver.getClass();
            Object obj2 = null;
            try {
                k kVar = Result.b;
                Bitmap bitmapB = in.swiggy.android.dosplitbill.utils.a.b(contentResolver, contact);
                if (bitmapB != null) {
                    if (bitmapB.getWidth() > 200 || bitmapB.getHeight() > 200) {
                        float fMax = 200.0f / Math.max(bitmapB.getWidth(), bitmapB.getHeight());
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapB, (int) (bitmapB.getWidth() * fMax), (int) (bitmapB.getHeight() * fMax), true);
                        bitmapCreateScaledBitmap.getClass();
                        bitmapB.recycle();
                        bitmapB = bitmapCreateScaledBitmap;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapB.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        bitmapB.recycle();
                        failure = Base64.encodeToString(byteArray, 2);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            com.facebook.appevents.c.j(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    failure = null;
                }
            } catch (Throwable th3) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th3);
            }
            if (!(failure instanceof Result.Failure)) {
                obj2 = failure;
            }
            arrayList.add(new ContactData(str, str2, (String) obj2));
        }
        return arrayList;
    }
}
