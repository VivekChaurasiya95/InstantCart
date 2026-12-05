package in.swiggy.android.track.deliveryInstructions;

import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {
    public static final DeliveryInstructions a(DeliveryInstructions deliveryInstructions) {
        String address_animation_id;
        long address_id = deliveryInstructions != null ? deliveryInstructions.getAddress_id() : 0L;
        if (deliveryInstructions == null || (address_animation_id = deliveryInstructions.getAddress_animation_id()) == null) {
            address_animation_id = "";
        }
        return new DeliveryInstructions(true, null, null, address_id, address_animation_id, null, 38, null);
    }
}
