package in.swiggy.android.feature.chatbubble;

import androidx.lifecycle.MutableLiveData;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MutableLiveData f47849a = new MutableLiveData();
    public static List b;

    public static final List a() {
        List list = b;
        return list == null ? EmptyList.f87280a : list;
    }

    public static String b() {
        List listA = a();
        if (listA.isEmpty()) {
            return "Support";
        }
        List conversations = ((in.swiggy.android.tejas.feature.chathead.models.a) CollectionsKt.U(listA)).getConversations();
        if (conversations == null) {
            conversations = EmptyList.f87280a;
        }
        return !conversations.isEmpty() ? String.valueOf(((in.swiggy.android.tejas.feature.chathead.models.c) CollectionsKt.U(conversations)).getType()) : "Support";
    }

    public static int c(List list) {
        int size = list.size();
        int size2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            List conversations = ((in.swiggy.android.tejas.feature.chathead.models.a) list.get(i2)).getConversations();
            if (conversations == null) {
                conversations = EmptyList.f87280a;
            }
            size2 += conversations.size();
        }
        return size2;
    }

    public static final void d(List list) {
        in.swiggy.android.tejas.feature.chathead.models.a aVar;
        List conversations;
        in.swiggy.android.tejas.feature.chathead.models.c cVar;
        in.swiggy.android.tejas.feature.chathead.models.a aVar2;
        List conversations2;
        in.swiggy.android.tejas.feature.chathead.models.c cVar2;
        if (list != null) {
            if (b == null) {
                b = list;
            }
            List list2 = b;
            Integer numValueOf = list2 != null ? Integer.valueOf(c(list2)) : null;
            if (numValueOf != null) {
                if (numValueOf.intValue() != c(list)) {
                    b = list;
                }
            }
            f47849a.postValue(b);
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                List conversations3 = ((in.swiggy.android.tejas.feature.chathead.models.a) list.get(i2)).getConversations();
                if (conversations3 == null) {
                    conversations3 = EmptyList.f87280a;
                }
                int size2 = conversations3.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    in.swiggy.android.tejas.feature.chathead.models.c cVar3 = (in.swiggy.android.tejas.feature.chathead.models.c) conversations3.get(i3);
                    List list3 = b;
                    if (((list3 == null || (aVar2 = (in.swiggy.android.tejas.feature.chathead.models.a) list3.get(i2)) == null || (conversations2 = aVar2.getConversations()) == null || (cVar2 = (in.swiggy.android.tejas.feature.chathead.models.c) conversations2.get(i3)) == null) ? null : cVar2.getRead()) == null && Intrinsics.e(cVar3.getType(), "support")) {
                        cVar3.g(Boolean.TRUE);
                    } else {
                        List list4 = b;
                        cVar3.g((list4 == null || (aVar = (in.swiggy.android.tejas.feature.chathead.models.a) list4.get(i2)) == null || (conversations = aVar.getConversations()) == null || (cVar = (in.swiggy.android.tejas.feature.chathead.models.c) conversations.get(i3)) == null) ? null : cVar.getRead());
                    }
                }
            }
            b = list;
        }
    }

    public static void e() {
        b = null;
    }

    public static void f(long j2, String str, boolean z) {
        List conversations;
        in.swiggy.android.tejas.feature.chathead.models.a aVar;
        List conversations2;
        in.swiggy.android.tejas.feature.chathead.models.c cVar;
        in.swiggy.android.tejas.feature.chathead.models.a aVar2;
        List conversations3;
        in.swiggy.android.tejas.feature.chathead.models.c cVar2;
        in.swiggy.android.tejas.feature.chathead.models.a aVar3;
        List conversations4;
        in.swiggy.android.tejas.feature.chathead.models.c cVar3;
        in.swiggy.android.tejas.feature.chathead.models.a aVar4;
        Collection collection = b;
        if (collection == null) {
            collection = EmptyList.f87280a;
        }
        int size = collection.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = b;
            if (list == null || (aVar4 = (in.swiggy.android.tejas.feature.chathead.models.a) list.get(i2)) == null || (conversations = aVar4.getConversations()) == null) {
                conversations = EmptyList.f87280a;
            }
            int size2 = conversations.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (x.q(str, ((in.swiggy.android.tejas.feature.chathead.models.c) conversations.get(i3)).getId(), false)) {
                    List list2 = b;
                    Long updatedAt = (list2 == null || (aVar3 = (in.swiggy.android.tejas.feature.chathead.models.a) list2.get(i2)) == null || (conversations4 = aVar3.getConversations()) == null || (cVar3 = (in.swiggy.android.tejas.feature.chathead.models.c) conversations4.get(i3)) == null) ? null : cVar3.getUpdatedAt();
                    updatedAt.getClass();
                    if (j2 > updatedAt.longValue()) {
                        List list3 = b;
                        if (list3 != null && (aVar2 = (in.swiggy.android.tejas.feature.chathead.models.a) list3.get(i2)) != null && (conversations3 = aVar2.getConversations()) != null && (cVar2 = (in.swiggy.android.tejas.feature.chathead.models.c) conversations3.get(i3)) != null) {
                            cVar2.g(Boolean.valueOf(z));
                        }
                        List list4 = b;
                        if (list4 != null && (aVar = (in.swiggy.android.tejas.feature.chathead.models.a) list4.get(i2)) != null && (conversations2 = aVar.getConversations()) != null && (cVar = (in.swiggy.android.tejas.feature.chathead.models.c) conversations2.get(i3)) != null) {
                            cVar.h(Long.valueOf(j2));
                        }
                    }
                }
            }
        }
    }
}
