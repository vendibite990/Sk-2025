package com.example.MD;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface ApiService {
    @FormUrlEncoded
    @POST("placeorder.php")
    Call<Void> placeOrder(
            @Field("machine_id") String machineId,
            @Field("order_details") String orderDetails,
            @Field("amount") int amount
    );
}
