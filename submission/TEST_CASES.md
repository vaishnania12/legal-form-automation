# Test Case Catalogue
| ID | Scenario | Technique | Expected result | Priority |
|---|---|---|---|---|
| FV001 | Valid submission | Positive | Success message | High |
| FV002 | Name below minimum (1 char) | BVA | Name error | High |
| FV003 | Name above maximum (61 chars) | BVA | Name error | Medium |
| FV004 | Invalid email | Equivalence partition | Email error | High |
| FV005 | Phone shorter than 10 digits | BVA | Phone error | High |
| FV006 | Matter type not selected | Negative | Matter error | High |
| FV007 | Summary below minimum | BVA | Summary error | High |
| FV008 | Consent unchecked | Negative | Consent error | High |
| FV009 | Name missing | Negative | Name error | High |
| FV010 | Name exactly 2 chars | BVA | Accept | High |
| FV011 | Name exactly 60 chars | BVA | Accept | Medium |
| FV012 | Summary exactly 10 chars | BVA | Accept | High |
| FV013 | Summary exactly 1,000 chars | BVA | Accept | Medium |
| FV014 | Summary 1,001 chars | BVA | Reject | Medium |
| FV015 | Email missing | Negative | Email error | High |
| FV016 | Phone missing | Negative | Phone error | High |
| FV017 | Consent missing | Negative | Consent error | High |
| FV018 | Keyboard focus order | Accessibility | Logical order | Medium |
| FV019 | Programmatic labels | Accessibility | Labels associated | High |
| FV020 | Invalid state announced | Accessibility | ARIA attributes present | High |

The executable CSV includes FV001–FV009. FV010–FV020 are the designed extension cases; add the corresponding rows/tests before reporting them as executed. The form HTML enforces the stated assumed boundaries.
