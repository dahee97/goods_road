insert into shops(id, name, category, address, lat, lng, created_at, updated_at) values
                                                                                     (1,'굿즈 팩토리 홍대점','애니','서울 마포구 연남동',37.561,126.925, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (2,'애니 스토어 강남','애니','서울 강남구 역삼동',37.501,127.027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (3,'피규어 하우스 잠실','피규어','서울 송파구 잠실동',37.513,127.102, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

insert into products(id, title, brand, status, image_url, shop_id, created_at, updated_at) values
                                                                                               (1,'주술회전 피규어 이타도리','SEGA','IN_STOCK','https://picsum.photos/seed/itadori/400/400',1,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP),
                                                                                               (2,'블루락 포토카드 세트','ANIPLUS','IN_STOCK','https://picsum.photos/seed/bluelock/400/400',2,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP),
                                                                                               (3,'원피스 루피 티셔츠','BANDAI','SOLD_OUT','https://picsum.photos/seed/onepiece/400/400',2,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);
