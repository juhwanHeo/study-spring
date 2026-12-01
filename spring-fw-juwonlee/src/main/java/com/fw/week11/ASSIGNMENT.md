# 11주차 과제: Validation, Data Binding, Type Conversion

Issue: #110

## 1. DataBinder와 Validator로 회원가입 정보 검증

- `SignupForm`: `name`(String), `age`(Integer)
- `SignupFormValidator implements Validator`
  - `supports()`: 검증 가능한 클래스인지 확인
  - `validate()`: 이름 필수·공백 불가, 나이 필수·14 이상
  - 오류 등록은 `Errors.rejectValue()` 또는 `ValidationUtils` 사용
- `DataBinder` + `MutablePropertyValues`로 문자열 입력을 바인딩 (필드 직접 대입 금지)
- `DataBinder`에 Validator 등록 → 바인딩 후 검증 실행
- `src/main/resources/week11/messages.properties`: 이름/나이 검증 메시지, `typeMismatch` 메시지
- `MessageSource`로 각 오류의 메시지 조회
- 실행 입력: (`"홍길동"`, `"20"`) 정상 / (`" "`, `"13"`) 검증 실패 / (`"홍길동"`, `"abc"`) typeMismatch
- 출력: 바인딩된 이름·나이, 전체 오류 개수, 필드 오류별 필드명·오류 코드 목록·최종 메시지

## 2. Converter와 Formatter로 주문 정보 변환

- `OrderForm`: `productCode`(ProductCode), `deliveryDate`(LocalDate)
- `ProductCode`: 상품 코드 문자열 보관
- `Converter<String, ProductCode>`: 앞뒤 공백 제거 + 대문자 변환, 공백 제거 결과가 빈 문자열이면 `IllegalArgumentException`
- `Formatter<LocalDate>`: `2026/10/25` 형식 parse/print, 존재하지 않는 날짜(`2026/02/30`)는 실패
- 스프링 기본 Formatter 사용 금지 (직접 구현)
- ConversionService를 DataBinder에 설정해 문자열 입력 바인딩 (바인딩 전 Converter/Formatter 직접 호출 금지)
- 실행 입력: (`" book-001 "`, `"2026/10/25"`) 정상 / (`" "`, `"2026/10/25"`) 상품 코드 오류 / (`"book-001"`, `"2026/02/30"`) 날짜 오류
- 정상: 상품 코드, 배송일, ConversionService로 배송일을 다시 문자열로 변환한 결과 출력
- 오류: 오류 필드명과 오류 코드 출력

## 제출물 (사용자 직접 처리)

- 실행 결과 이미지 PR 첨부, PR 본문에 `#110` 기재, 리뷰어는 김인서·조수현 중 1명 필수
- PR 본문 서술 항목
  - 데이터 바인딩 오류와 검증 오류의 차이
  - 하나의 필드 오류에 여러 메시지 코드가 생성되는 이유
  - 여러 메시지 코드 중 최종 메시지를 선택하는 순서
  - Converter와 Formatter의 역할 차이
  - ConversionService와 DataBinder의 관계
  - Formatter의 Locale 매개변수가 필요한 상황
