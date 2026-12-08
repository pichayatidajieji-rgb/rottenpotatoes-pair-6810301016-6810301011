# Review of docs/ai/l4-testcases.md
Reviewers: pichayatidajieji-rgb and SuppanartP. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| TC-01 | เป็นตัวแทนของวันที่ก่อนวันเริ่มบังคับ rating ผลลัพธ์ false ถูกต้อง | เก็บ |
| TC-02 | วันที่ 31 ตุลาคม 1968 เป็น Boundary Value ก่อนวันเริ่มบังคับ rating ผลลัพธ์ false ถูกต้อง | เก็บ |
| TC-03 | วันที่ 1 พฤศจิกายน 1968 เป็นวันเริ่มบังคับ rating ผลลัพธ์ true ถูกต้อง | เก็บ |
| TC-04 | วันที่ 2 พฤศจิกายน 1968 เป็นวันที่หลัง Boundary Value ผลลัพธ์ true ถูกต้อง | เก็บ |
| TC-05 | เป็นตัวแทนของวันที่หลังวันเริ่มบังคับ rating ผลลัพธ์ true ถูกต้อง | เก็บ |
| TC-06 | ซ้ำกับ TC-01 ใน partition ก่อนวันเริ่มบังคับ rating | ตัด |
| TC-07 | LocalDate.MIN เป็นค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ Boundary Value ของ contract | ตัด |
| TC-08 | LocalDate.MAX เป็นค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ Boundary Value ของ contract | ตัด |
| TC-09 | Contract ระบุว่า releaseDate เป็น null ต้องเกิด NullPointerException | เก็บ |
| TC-10 | DP1 × RT1 ผลลัพธ์ true ถูกต้องตาม contract | เก็บ |
| TC-11 | DP1 × RT2 ผลลัพธ์ true ถูกต้องตาม contract | เก็บ |
| TC-12 | วันที่ก่อนวันขอบและไม่มี rating ผลลัพธ์ true ถูกต้อง | เก็บ |
| TC-13 | วันที่ก่อนวันขอบและมี rating ผลลัพธ์ true ถูกต้อง | เก็บ |
| TC-14 | วันที่เริ่มบังคับ rating และไม่มี rating ผลลัพธ์ false ถูกต้อง | เก็บ |
| TC-15 | วันที่เริ่มบังคับ rating และมี rating ผลลัพธ์ true ถูกต้อง | เก็บ |
| TC-16 | ซ้ำกับ TC-15 เพราะ contract สนใจเพียงว่ามี rating หรือไม่ | ตัด |
| TC-17 | ซ้ำกับ TC-15 เพราะ contract ไม่ได้กำหนดเงื่อนไขเฉพาะ PG-13 | ตัด |
| TC-18 | ซ้ำกับ TC-15 เพราะ contract ไม่ได้กำหนดเงื่อนไขเฉพาะ R | ตัด |
| TC-19 | ซ้ำกับ TC-15 เพราะ contract ไม่ได้กำหนดเงื่อนไขเฉพาะ NC-17 | ตัด |
| TC-20 | วันที่หลังวันเริ่มบังคับ rating และไม่มี rating ผลลัพธ์ false ถูกต้อง | เก็บ |
| TC-21 | วันที่หลังวันเริ่มบังคับ rating และมี rating ผลลัพธ์ true ถูกต้อง | เก็บ |
| TC-22 | ซ้ำกับ TC-20 ใน partition DP2 × RT1 | ตัด |
| TC-23 | ซ้ำกับ TC-10 ใน partition DP1 × RT1 | ตัด |
| TC-24 | LocalDate.MAX เป็นค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ Boundary Value | ตัด |
| TC-25 | releaseDate เป็น null ต้องเกิด NullPointerException ตาม contract | เก็บ |
| TC-26 | ซ้ำกับ TC-25 เพราะผลไม่ขึ้นกับ rating เมื่อ releaseDate เป็น null | ตัด |
| TC-27 | เป็นการทดสอบค่าคงที่ MPAA_START ไม่ใช่การทดสอบสอง methods ตามโจทย์ | ตัด |
| TC-28 | เพิ่มกรณี isAllowed(1968-11-02, G) เพื่อให้ครอบคลุมวันที่หลังวันขอบร่วมกับ rating ที่มีค่า | เพิ่ม |
| Partitions: RP1, RP2, RP3 | แบ่ง partition ของ requiresRating ได้ถูกต้อง | เก็บ |
| Boundary Values ของ requiresRating | วันที่ 1968-10-31, 1968-11-01 และ 1968-11-02 ครอบคลุมก่อนวันขอบ วันขอบ และหลังวันขอบ | เก็บ |
| Extra extremes: LocalDate.MIN และ LocalDate.MAX | เป็นค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ Boundary Value ของ contract | ตัด |
| Partitions: DP1, DP2, DP3 | แบ่ง partition ของ releaseDate สำหรับ isAllowed ได้ถูกต้อง | เก็บ |
| Partitions: RT1 และ RT2 | แบ่ง rating เป็นไม่มีค่าและมีค่าได้ถูกต้อง | เก็บ |
| ทดสอบ rating ทั้งห้าค่าบนวันเริ่มต้น | ไม่จำเป็นต้องทดสอบครบทุก enum เพราะ contract ระบุเพียงว่าต้องมี rating | แก้ |
| Expected results ของ DP1×RT1, DP1×RT2, DP2×RT1 และ DP2×RT2 | ผลลัพธ์ทั้งสี่ combination ถูกต้องตาม contract | เก็บ |
| Boundary values crossed with null and present ratings | ยังไม่มีกรณีวันที่ 2 พฤศจิกายน 1968 ที่มี rating จึงควรเพิ่ม TC-28 | แก้ |
| Undecided 1: ความถูกต้องของ rating ตามวันที่ | Contract ไม่ได้กำหนดว่าหนังแต่ละเรื่องต้องใช้ rating ประเภทใด | เก็บ |
| Undecided 2: หนังปี 1900 ในระบบโดยรวม | กฎปี 1930 เป็นหน้าที่ของ Movie จึงสรุปผลของระบบโดยรวมจาก ReleasePolicy ไม่ได้ | เก็บ |
| Undecided 3: วันที่ในอนาคต | Contract ไม่ได้กำหนดว่าหนังที่ยังไม่ฉายถูกต้องหรือไม่ แต่ผลของเมธอดตามกฎวันที่ยังตัดสินได้ | แก้ |
| Undecided 4: private constructor หรือการสร้าง instance | ไม่ใช่กรณีทดสอบของสอง methods ที่โจทย์กำหนด | ตัด |
| Undecided 5: Exception อื่นนอกเหนือจาก NullPointerException | Contract ไม่ได้ระบุการรับประกันเกี่ยวกับ exception อื่นทั้งหมด | เก็บ |
| Undecided 6: Concurrency | ไม่ใช่เงื่อนไขที่ contract กำหนดสำหรับการทดสอบสอง methods | ตัด |
| Undecided 7: การแก้ MPAA_START ด้วย Reflection | เป็นเรื่องนอกขอบเขต black-box testing | ตัด |
| Undecided 8: ความถูกต้องทางประวัติศาสตร์ของวันที่ MPAA | การทดสอบยึดวันที่ตาม contract ไม่ได้ตรวจสอบข้อเท็จจริงทางประวัติศาสตร์ | ตัด |
| Assumption 1: Javadoc เป็น oracle | เป็นแนวทางที่ถูกต้อง เพราะโจทย์กำหนดให้ยึด contract เป็นหลัก | เก็บ |
| Assumption 2: Rating มีห้าค่าคงที่ | ข้อมูล enum ทั้งห้าค่าระบุไว้แล้วในโจทย์ จึงไม่ใช่ assumption | ตัด |
| Assumption 3: ใช้ ISO proleptic Gregorian calendar | เป็นพฤติกรรมของ LocalDate ใน Java และไม่ใช่กฎที่ระบุซ้ำใน contract | เก็บ |
| Assumption 4: null rating หมายถึงไม่มี rating | Contract ระบุไว้ใน @param แล้ว จึงไม่ใช่ assumption | ตัด |
| Assumption 5: ตรวจเฉพาะ return value และ exception | เป็นขอบเขตการทดสอบที่เลือกใช้ ควรแยกจากคุณสมบัติ pure functions | แก้ |
| Assumption 6: แต่ละ call เป็นอิสระต่อกัน | Contract ระบุว่า methods เป็น pure functions อยู่แล้ว | ตัด |
| Assumption 7: กฎปี 1930 อยู่นอกขอบเขต | Contract ระบุไว้ชัดเจนว่าเป็นหน้าที่ของ Movie ไม่ใช่ assumption | ตัด |

Kept: การแบ่ง partition ของ releaseDate และ rating รวมถึง Boundary Values วันที่ 31 ตุลาคม 1968, 1 พฤศจิกายน 1968 และ 2 พฤศจิกายน 1968 ถูกต้องตาม contract

Counts: แก้ 4 ตัด 21 เพิ่ม 1 เก็บ 26

Contract changed: none